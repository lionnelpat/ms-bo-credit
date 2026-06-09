# ==============================================================
# Makefile — ms-bo-credit
# CBAO Groupe — DigiCred
# ==============================================================
# Prérequis : ms-simulateur-credit doit être démarré en premier
# afin que le réseau digicred-network et les services partagés
# (Consul, Redis, Adminer) soient disponibles.
#
# Usage : make <cible>
# Exemple : make up       → démarre postgres-bo + ms-bo-credit
#           make run      → lance le microservice en local (sans Docker)
# ==============================================================

# ── Variables ──────────────────────────────────────────────────
APP_NAME       := ms-bo-credit
DOCKER_COMPOSE := docker compose
MAVEN          := ./mvnw
PROFILE        := default
JAR_PATH       := target/$(APP_NAME)-*.jar
CONSUL_ADDR    := http://localhost:8500

# Services partagés (depuis ms-simulateur-credit)
POSTGRES_BO_CONTAINER := digicred-postgres-bo
MS_CONTAINER          := digicred-bo-credit

# Couleurs terminal
RESET  := \033[0m
BOLD   := \033[1m
GREEN  := \033[32m
YELLOW := \033[33m
CYAN   := \033[36m
RED    := \033[31m

# ── Cible par défaut ───────────────────────────────────────────
.DEFAULT_GOAL := help

.PHONY: help \
        up down stop restart status \
        logs db-logs \
        build run run-dev run-staging test clean \
        docker-build docker-up docker-down docker-logs docker-rebuild \
        consul-push consul-push-common consul-push-dev consul-push-prod consul-ui \
        check-java check-network

# ==============================================================
# AIDE
# ==============================================================

help:
	@echo ""
	@echo "$(BOLD)$(CYAN)╔══════════════════════════════════════════════════╗$(RESET)"
	@echo "$(BOLD)$(CYAN)║          ms-bo-credit — Makefile                 ║$(RESET)"
	@echo "$(BOLD)$(CYAN)╚══════════════════════════════════════════════════╝$(RESET)"
	@echo ""
	@echo "$(BOLD)$(YELLOW)⚠ Prérequis : ms-simulateur-credit doit être démarré$(RESET)"
	@echo "$(YELLOW)  (fournit : Consul · Redis · Adminer · digicred-network)$(RESET)"
	@echo ""
	@echo "$(BOLD)Stack Docker (postgres-bo + microservice) :$(RESET)"
	@echo "  $(GREEN)make up$(RESET)              Démarre postgres-bo + ms-bo-credit"
	@echo "  $(GREEN)make down$(RESET)            Arrête + supprime conteneurs et volume"
	@echo "  $(GREEN)make stop$(RESET)            Arrête sans supprimer"
	@echo "  $(GREEN)make restart$(RESET)         Redémarre les conteneurs"
	@echo "  $(GREEN)make status$(RESET)          État des conteneurs"
	@echo "  $(GREEN)make logs$(RESET)            Logs ms-bo-credit en temps réel"
	@echo "  $(GREEN)make db-logs$(RESET)         Logs postgres-bo en temps réel"
	@echo "  $(GREEN)make docker-rebuild$(RESET)  Rebuild l'image + redémarre le microservice"
	@echo ""
	@echo "$(BOLD)Consul :$(RESET)"
	@echo "  $(GREEN)make consul-push$(RESET)     Pousse toutes les configs dans le KV Consul"
	@echo "  $(GREEN)make consul-push-common$(RESET) Config commune uniquement"
	@echo "  $(GREEN)make consul-push-dev$(RESET) Config dev uniquement"
	@echo "  $(GREEN)make consul-push-prod$(RESET) Config prod uniquement"
	@echo "  $(GREEN)make consul-ui$(RESET)       Ouvre l'UI Consul dans le navigateur"
	@echo ""
	@echo "$(BOLD)Application locale (sans Docker) :$(RESET)"
	@echo "  $(GREEN)make build$(RESET)           Compile + package (sans tests)"
	@echo "  $(GREEN)make run$(RESET)             Lance localement (profil default)"
	@echo "  $(GREEN)make run-dev$(RESET)         Lance localement (profil dev)"
	@echo "  $(GREEN)make run-staging$(RESET)     Lance localement (profil staging)"
	@echo "  $(GREEN)make test$(RESET)            Lance les tests"
	@echo "  $(GREEN)make clean$(RESET)           Nettoie les artefacts de build"
	@echo ""
	@echo "$(BOLD)URLs utiles (après démarrage) :$(RESET)"
	@echo "  API           → http://localhost:8082/api/v1"
	@echo "  Actuator      → http://localhost:8082/actuator/health"
	@echo "  Consul UI     → http://localhost:8500/ui"
	@echo "  Adminer       → http://localhost:8090"
	@echo "  PostgreSQL BO → localhost:5433  (db: digicred_bo / user: digicred)"
	@echo ""

# ==============================================================
# VÉRIFICATIONS
# ==============================================================

check-java:
	@JAVA_VER=$$(java -version 2>&1 | awk -F[\"\.] '/version/ {print $$2}'); \
	if [ "$$JAVA_VER" != "21" ]; then \
		echo "$(RED)✖ Java 21 requis — version détectée : $$JAVA_VER$(RESET)"; \
		exit 1; \
	else \
		echo "$(GREEN)✔ Java $$JAVA_VER détecté$(RESET)"; \
	fi

## Vérifie que le réseau digicred-network existe (créé par ms-simulateur-credit)
check-network:
	@if ! docker network ls --format '{{.Name}}' | grep -q '^digicred-network$$'; then \
		echo "$(RED)✖ Réseau digicred-network introuvable$(RESET)"; \
		echo ""; \
		echo "  Lancez d'abord ms-simulateur-credit :"; \
		echo "    cd ../ms-simulateur-credit && make docker-up"; \
		echo ""; \
		exit 1; \
	else \
		echo "$(GREEN)✔ Réseau digicred-network disponible$(RESET)"; \
	fi

# ==============================================================
# STACK DOCKER (postgres-bo + microservice)
# Services partagés (Consul, Redis, Adminer) déjà fournis par ms-simulateur-credit
# ==============================================================

## Démarre postgres-bo + ms-bo-credit (build si nécessaire)
up: check-network
	@echo "$(CYAN)▶ Démarrage de ms-bo-credit...$(RESET)"
	@$(DOCKER_COMPOSE) up -d --build --wait
	@echo "$(GREEN)✔ ms-bo-credit démarré$(RESET)"
	@echo ""
	@echo "  API      → http://localhost:8082/api/v1"
	@echo "  Actuator → http://localhost:8082/actuator/health"
	@echo "  DB (BO)  → localhost:5433  (digicred_bo)"
	@echo ""

## Arrête et supprime les conteneurs + volume postgres-bo
down:
	@echo "$(YELLOW)▶ Arrêt et suppression de ms-bo-credit...$(RESET)"
	@$(DOCKER_COMPOSE) down -v
	@echo "$(GREEN)✔ Conteneurs et volumes supprimés$(RESET)"

## Arrête sans supprimer les données
stop:
	@echo "$(YELLOW)▶ Arrêt des conteneurs...$(RESET)"
	@$(DOCKER_COMPOSE) stop
	@echo "$(GREEN)✔ Conteneurs arrêtés$(RESET)"

## Redémarre les conteneurs
restart:
	@echo "$(CYAN)▶ Redémarrage...$(RESET)"
	@$(DOCKER_COMPOSE) restart
	@echo "$(GREEN)✔ Redémarré$(RESET)"

## État des conteneurs de ce projet
status:
	@$(DOCKER_COMPOSE) ps

## Logs du microservice ms-bo-credit en temps réel
logs:
	@$(DOCKER_COMPOSE) logs -f ms-bo-credit

## Logs de postgres-bo en temps réel
db-logs:
	@$(DOCKER_COMPOSE) logs -f postgres-bo

## Rebuild l'image et redémarre uniquement le microservice (sans toucher à postgres-bo)
docker-rebuild:
	@echo "$(CYAN)▶ Rebuild + redémarrage de ms-bo-credit...$(RESET)"
	@$(DOCKER_COMPOSE) up -d --build --no-deps ms-bo-credit
	@echo "$(GREEN)✔ Microservice redémarré$(RESET)"

# Alias pour compatibilité avec les habitudes du simulateur
docker-build:
	@$(DOCKER_COMPOSE) build ms-bo-credit

docker-up: up
docker-down: down
docker-logs: logs

# ==============================================================
# CONSUL — Gestion de la configuration centralisée
# ==============================================================

## Pousse toutes les configs KV Consul (common + dev + prod)
consul-push: consul-push-common consul-push-dev consul-push-prod
	@echo "$(GREEN)✔ Toutes les configurations Consul mises à jour$(RESET)"
	@echo "  UI → $(CONSUL_ADDR)/ui/dc1/kv/config"

## Pousse la config commune
consul-push-common:
	@echo "$(CYAN)▶ Push config/ms-bo-credit/data...$(RESET)"
	@curl -sf -X PUT \
		--data-binary @consul/ms-bo-credit.yml \
		$(CONSUL_ADDR)/v1/kv/config/ms-bo-credit/data > /dev/null
	@echo "  $(GREEN)✔ config/ms-bo-credit/data$(RESET)"

## Pousse la config dev
consul-push-dev:
	@echo "$(CYAN)▶ Push config/ms-bo-credit,dev/data...$(RESET)"
	@curl -sf -X PUT \
		--data-binary @consul/ms-bo-credit-dev.yml \
		"$(CONSUL_ADDR)/v1/kv/config/ms-bo-credit,dev/data" > /dev/null
	@echo "  $(GREEN)✔ config/ms-bo-credit,dev/data$(RESET)"

## Pousse la config prod
consul-push-prod:
	@echo "$(CYAN)▶ Push config/ms-bo-credit,prod/data...$(RESET)"
	@curl -sf -X PUT \
		--data-binary @consul/ms-bo-credit-prod.yml \
		"$(CONSUL_ADDR)/v1/kv/config/ms-bo-credit,prod/data" > /dev/null
	@echo "  $(GREEN)✔ config/ms-bo-credit,prod/data$(RESET)"

## Ouvre l'UI Consul dans le navigateur
consul-ui:
	@open $(CONSUL_ADDR)/ui/dc1/kv/config/ms-bo-credit/edit 2>/dev/null || \
		xdg-open $(CONSUL_ADDR)/ui/dc1/kv/config/ms-bo-credit/edit 2>/dev/null || \
		echo "$(CYAN)UI Consul → $(CONSUL_ADDR)/ui/dc1/kv$(RESET)"

# ==============================================================
# APPLICATION LOCALE (run sans Docker)
# ==============================================================

## Compile + package sans tests
build: check-java
	@echo "$(CYAN)▶ Build de $(APP_NAME)...$(RESET)"
	@$(MAVEN) clean package -DskipTests -q
	@echo "$(GREEN)✔ Build terminé → $(JAR_PATH)$(RESET)"

## Lance localement (profil default — Consul désactivé)
run: check-java
	@echo "$(CYAN)▶ Démarrage de $(APP_NAME) [local]...$(RESET)"
	@echo "  Port     : 8082"
	@echo "  Consul   : désactivé"
	@echo "  Actuator : http://localhost:8082/actuator/health"
	@echo ""
	@$(MAVEN) spring-boot:run -q

## Lance localement avec le profil dev (Consul requis)
run-dev: check-java
	@echo "$(CYAN)▶ Démarrage de $(APP_NAME) [dev]...$(RESET)"
	@$(MAVEN) spring-boot:run -Dspring-boot.run.profiles=dev

## Lance localement avec le profil staging
run-staging: check-java
	@echo "$(CYAN)▶ Démarrage de $(APP_NAME) [staging]...$(RESET)"
	@$(MAVEN) spring-boot:run -Dspring-boot.run.profiles=staging

## Lance les tests
test: check-java
	@echo "$(CYAN)▶ Exécution des tests...$(RESET)"
	@$(MAVEN) test -Dspring.profiles.active=test
	@echo "$(GREEN)✔ Tests terminés$(RESET)"

## Nettoie les artefacts de build
clean:
	@echo "$(YELLOW)▶ Nettoyage...$(RESET)"
	@$(MAVEN) clean -q
	@echo "$(GREEN)✔ Build nettoyé$(RESET)"
