-- Adminer 5.2.1 PostgreSQL 16.10 dump

DROP TABLE IF EXISTS "agence";
CREATE TABLE "public"."agence" (
    "id" uuid NOT NULL,
    "code" character varying(20) NOT NULL,
    "code_secondaire" character varying(20) NOT NULL,
    "nom" character varying(150) NOT NULL,
    "agency_group" character varying(100),
    "actif" boolean DEFAULT true NOT NULL,
    "zone_id" uuid NOT NULL,
    "created_at" timestamp NOT NULL,
    "created_by" character varying(100) NOT NULL,
    "updated_at" timestamp,
    "updated_by" character varying(100),
    "deleted_at" timestamp,
    "deleted_by" character varying(100),
    CONSTRAINT "agence_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

CREATE UNIQUE INDEX uq_agence_code_secondaire ON public.agence USING btree (code_secondaire);

CREATE INDEX idx_agence_code ON public.agence USING btree (code);

CREATE INDEX idx_agence_zone ON public.agence USING btree (zone_id);

INSERT INTO "agence" ("id", "code", "code_secondaire", "nom", "agency_group", "actif", "zone_id", "created_at", "created_by", "updated_at", "updated_by", "deleted_at", "deleted_by") VALUES
('09daeef1-ce2f-5b2a-81b7-90ee65d3268c',	'01283',	'01283',	'CBAO COLOBANE',	'DAKAR',	'1',	'ea6d146e-179a-54e9-ba1e-55870e14757c',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('395dfb95-826e-5ef3-8e0a-910079da1d6c',	'01217',	'01217',	'CBAO SOUMBEDIOUNE',	'DAKAR',	'1',	'e9cc1fbf-0f77-5720-bf81-c194ec3bf2fb',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('6ff735cc-c5fb-536f-8e20-afd084775310',	'01228',	'01228',	'CBAO MEDINA',	'DAKAR',	'1',	'e9cc1fbf-0f77-5720-bf81-c194ec3bf2fb',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('2bcc28c6-6efb-5626-919e-09ed5f096cd8',	'01201',	'1201B',	'AGENCE VIP SIEGE',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('65cc839a-0e80-57a9-86dd-e44ae6e554cb',	'01208',	'01208',	'CBAO BLAISE DIAGNE',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('e06b279a-a57d-5238-8f4a-fa32f104e4b2',	'01304',	'01304',	'CBAO JEAN JAURES',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('bc089ef4-9789-5c01-8f35-036b4d2b3752',	'01203',	'01203',	'AGENCE KERMEL',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('d506a2fc-20af-5c24-82e4-1d8d5c2a243e',	'01201',	'1201C',	'CBAO POMPIDOU',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('5fb0bef0-0148-58b1-b180-b78b0c06ed46',	'01306',	'01306',	'CBAO POMPIER',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('c41f180d-0c54-5db7-b658-2bbed749bd4c',	'01301',	'01301',	'CBAO PEYTAVIN',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('c6bacd47-3cc1-5184-92ab-49df8ec4daf9',	'01305',	'01305',	'CBAO LAMINE GUEYE',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('d3f26d68-b85b-53f0-a84a-c993046b14e1',	'01241',	'01241',	'CBAO DAARAY JAMBAAR YI',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('f2fe3166-d4b4-5d58-ae8b-e4e5eb24e976',	'01307',	'01307',	'CBAO ZONE INDUSTRIELLE 2',	'DAKAR',	'1',	'648c45e8-a99d-52fa-a5a8-f9b56dc04145',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('6df43a90-5803-53f8-8914-5c3e5e145948',	'01273',	'01273',	'CBAO CAMBERENE',	'DAKAR',	'1',	'6eca53b2-c59f-59c2-a396-1ad6b1679b09',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('b1fae0a1-5cff-588d-ae79-c6fedbfce1a4',	'01285',	'01285',	'CBAO GRAND MEDINE',	'DAKAR',	'1',	'efd9109d-068e-5bd1-8ee1-19380d4f5f05',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('4ab7a51a-993c-5fb9-98a3-f809dc56a21a',	'01271',	'01271',	'CBAO GUEDIAWAYE',	'DAKAR',	'1',	'f0cc6f71-e21b-5a4e-a5ab-bec5c098cdb0',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('88fa86a7-8aa1-5a4d-b8b5-32e54a2711c0',	'01281',	'01281',	'CBAO BENE BARAQUE',	'DAKAR',	'1',	'11735b4d-8707-5636-b6cf-bc395dca7b10',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('1a506fdf-5bd1-5914-ad30-2f16ea1c1e04',	'01237',	'01237',	'CBAO KEUR MASSAR',	'DAKAR',	'1',	'11735b4d-8707-5636-b6cf-bc395dca7b10',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('f92a28fd-83c0-59a8-acae-418661af482a',	'01209',	'01209',	'CBAO PARCELLES ASSAINIES',	'DAKAR',	'1',	'4eef44aa-12f7-52dd-8da7-9f6a0bf3f1ca',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('1108be07-b1a3-5e75-afd3-811e3e453713',	'01316',	'01316',	'CBAO THIAROYE',	'DAKAR',	'1',	'7163e290-9ec5-5f34-8533-9ac5dacb98a6',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('a39286df-7b89-580a-b6ca-c7a9334a85c9',	'01314',	'01314',	'CBAO PIKINE 2',	'DAKAR',	'1',	'7163e290-9ec5-5f34-8533-9ac5dacb98a6',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('a12d6426-7117-54cf-9993-9ce245cea7fe',	'01215',	'01215',	'CBAO PIKINE',	'DAKAR',	'1',	'7163e290-9ec5-5f34-8533-9ac5dacb98a6',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('f48a2006-f510-5dab-a492-0e8f78429108',	'01227',	'01227',	'CBAO RUFISQUE',	'DAKAR',	'1',	'3bbcee36-f029-5263-bdbe-d3ea4d0bff73',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('58c23210-74dd-54c6-b2f5-8ae20e5d7a31',	'01239',	'01239',	'CBAO RUFISQUE OUEST',	'DAKAR',	'1',	'3bbcee36-f029-5263-bdbe-d3ea4d0bff73',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('639a666b-aa53-5121-bddd-017ebdef0fc6',	'01311',	'01311',	'CBAO CASTORS 2',	'DAKAR',	'1',	'0d021d44-c98b-543f-815c-0cc4f7afa440',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('3d779c89-7d04-5c3a-a394-aa5e29e21580',	'01289',	'01289',	'CBAO CASTORS',	'DAKAR',	'1',	'0d021d44-c98b-543f-815c-0cc4f7afa440',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('99080c77-d2ef-52dc-a515-d0cdfefd7394',	'01310',	'01310',	'CBAO CHEIKH ANTA DIOP',	'DAKAR',	'1',	'fc58abdd-f15e-5205-9eb1-6a464d600996',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('f5efd366-21d8-5109-8274-977d9696807d',	'01211',	'01211',	'CBAO PORTE FOIRE',	'DAKAR',	'1',	'ed4f1137-456b-5dc8-856a-aa95d57abedd',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('a39b8b86-e1e1-5e80-9f92-0f8982b67151',	'01312',	'01312',	'CBAO HLM',	'DAKAR',	'1',	'848715f9-0b6b-5386-87cc-7e29830f2f69',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('9d818549-d566-58b5-9521-2ac2c4eb2407',	'01242',	'01242',	'CBAO KEUR GORGUI',	'DAKAR',	'1',	'0cbf73ce-aab1-559b-998a-45d935ad03de',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('525f61b5-3ca7-53ca-bd77-1d16ca2d9ebd',	'01272',	'01272',	'CBAO LIBERTE 3',	'DAKAR',	'1',	'1cefa969-1e5f-5654-9af5-86e198df9e1c',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('783cda56-9b4a-5878-a4e4-c4a66e9aef7c',	'01284',	'01284',	'CBAO HANN MARISTE',	'DAKAR',	'1',	'dd92ba57-15c9-5cab-bc90-c21974ac9e3c',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('0cffb6da-4b13-5b63-bd7c-b8a6db3a0fdb',	'01270',	'01270',	'CBAO NGOR',	'DAKAR',	'1',	'03038e1a-996e-5dd2-86b2-4cc1f3f30868',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('b8cd7aa7-44d6-53c4-9dd2-ed54d0be9fe4',	'01248',	'01248',	'AGENCE BIRAGO DIOP',	'DAKAR',	'1',	'966f841c-7a9a-5fd0-9536-ed3ab11106ab',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('2c2965cc-6021-50dc-abb0-b20a5d86ff29',	'01309',	'01309',	'CBAO POINT E',	'DAKAR',	'1',	'966f841c-7a9a-5fd0-9536-ed3ab11106ab',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('4439e400-efc4-5b9a-b750-df6e17eeae82',	'01232',	'01232',	'CBAO SACRE COEUR VDN',	'DAKAR',	'1',	'd109c1e0-cbe7-55ae-b795-4d1589555a0d',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('4a7b887c-c593-5af7-ba3c-d8529b80666c',	'01229',	'01229',	'CBAO SIPRES',	'DAKAR',	'1',	'6e216fae-0e93-516f-be19-0b1faf9cc48d',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('d17c6db8-9557-550f-a122-cd4a58ee4a45',	'01333',	'01333',	'CBAO YOFF APECSY',	'DAKAR',	'1',	'39fdfd02-b5ae-558c-bc3d-36d8ee91ea2a',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('33ba2b80-a7aa-532f-83e1-8cb48a026bea',	'01313',	'01313',	'CBAO YOFF',	'DAKAR',	'1',	'39fdfd02-b5ae-558c-bc3d-36d8ee91ea2a',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('626f59e8-f8df-509e-8be6-f810f2baf617',	'02214',	'02214',	'CBAO KAOLACK',	'KAOLACK',	'1',	'ae950616-771f-514f-9e57-819f17cd3a20',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('05109779-b6bf-59e8-9258-2e4a779ada9d',	'02244',	'02244',	'CBAO KAOLACK RTE DE GOSSAS',	'KAOLACK',	'1',	'ae950616-771f-514f-9e57-819f17cd3a20',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('4ba3f39d-6d21-53dc-911a-974c2b9f5f8c',	'11287',	'11287',	'CBAO DIOURBEL',	'DIOURBEL',	'1',	'60d3b1c3-dc56-5b67-91d5-c4463087b4d8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('2c47b96b-fcfc-59ac-a1a3-f2afefd7b372',	'17318',	'17318',	'CBAO TOUBA DAROU MARNANE',	'DIOURBEL',	'1',	'60d3b1c3-dc56-5b67-91d5-c4463087b4d8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('c30299aa-cce8-54b0-aacc-52ac23198f01',	'17256',	'17256',	'CBAO DAROU MOUSTY',	'DIOURBEL',	'1',	'60d3b1c3-dc56-5b67-91d5-c4463087b4d8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('3b880a05-60d0-5d73-b44c-1aa94f40813b',	'17210',	'17210',	'CBAO TOUBA MADIYANA',	'DIOURBEL',	'1',	'60d3b1c3-dc56-5b67-91d5-c4463087b4d8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('feb2714f-5b19-5b2c-8f0e-adb15c3e6be4',	'17216',	'17216',	'CBAO TOUBA KHAIRA',	'DIOURBEL',	'1',	'60d3b1c3-dc56-5b67-91d5-c4463087b4d8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('1424736d-83f8-51d8-b234-9784e61b1e98',	'12249',	'12249',	'CBAO FATICK',	'FATICK',	'1',	'fd1aacfe-3871-5d4d-96ae-c22a9ab81224',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('098995eb-7698-5bfb-9fed-842d836eeffe',	'03204',	'03204',	'CBAO ZIGUINCHOR',	'ZIGUINCHOR',	'1',	'e70c08af-594c-5e02-9e09-0db5b2a7a1c8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('e29ee101-6d47-5d1b-baf4-4bd72ff50fd9',	'03205',	'03205',	'CBAO CAP SKIRRING',	'ZIGUINCHOR',	'1',	'e70c08af-594c-5e02-9e09-0db5b2a7a1c8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('5fc5ab10-3ddf-5c92-88e3-26d696f47570',	'03238',	'03238',	'CBAO BOUCOTE',	'ZIGUINCHOR',	'1',	'e70c08af-594c-5e02-9e09-0db5b2a7a1c8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('48b73d05-9494-5c3f-ad85-4a91e2f5c8c2',	'03207',	'03207',	'CBAO BIGNONA',	'ZIGUINCHOR',	'1',	'e70c08af-594c-5e02-9e09-0db5b2a7a1c8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('b66e2186-6085-5429-ac7a-7e4ef01da462',	'33490',	'33490',	'CBAO KEDOUGOU',	'KEDOUGOU',	'1',	'43f54166-e245-5c54-9f68-72d590e594c5',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('68af53b1-e464-5ee8-91b2-e69b812b60fd',	'06251',	'06251',	'CBAO KOLDA',	'KOLDA',	'1',	'1cbec643-a48e-5457-bcb6-eed7af567441',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('63f6e0f9-1d74-50ba-9411-4b121bbacc21',	'21590',	'21590',	'CBAO VELINGARA',	'KOLDA',	'1',	'1cbec643-a48e-5457-bcb6-eed7af567441',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('184673e0-aaf8-5864-bc18-e967da9fdf8b',	'05290',	'05290',	'CBAO TAMBACOUNDA 1',	'TAMBA',	'1',	'921328dd-f64b-5190-8496-d65345df8ba3',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('148b10ab-ae1d-56ef-9014-6943400589bc',	'05390',	'05390',	'CBAO TAMBA 2',	'TAMBA',	'1',	'921328dd-f64b-5190-8496-d65345df8ba3',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('4b3dc737-b451-572d-8ded-a5ea06bd9eab',	'04277',	'04277',	'CBAO THIES',	'THIES',	'1',	'3ad6e8e2-94f0-54c6-9d13-cb52a6e1164e',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('ba151feb-7bf9-5137-a762-726049c43b1a',	'04213',	'04213',	'CBAO THIES CONCORDE',	'THIES',	'1',	'3ad6e8e2-94f0-54c6-9d13-cb52a6e1164e',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('a5496fd4-a6dc-5c04-8ebb-6715188340b9',	'04277',	'4277B',	'CBAO THIES SOUSSE',	'THIES',	'1',	'3ad6e8e2-94f0-54c6-9d13-cb52a6e1164e',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('ff5ee11b-13e1-51d8-a612-36c3e297a04f',	'09286',	'09286',	'CBAO MBOUR',	'THIES',	'1',	'3ad6e8e2-94f0-54c6-9d13-cb52a6e1164e',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('0a87bf45-9144-5e52-9853-78245661db8b',	'09319',	'09319',	'CBAO SALY',	'THIES',	'1',	'3ad6e8e2-94f0-54c6-9d13-cb52a6e1164e',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('6cadd1c9-2315-5ff7-acfd-0ae3b2e997ec',	'09253',	'09253',	'CBAO SOMONE',	'THIES',	'1',	'3ad6e8e2-94f0-54c6-9d13-cb52a6e1164e',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('74d5b19b-6dd9-5659-a710-6d905aca3fdc',	'34231',	'34231',	'CBAO TIVAOUANE',	'THIES',	'1',	'3ad6e8e2-94f0-54c6-9d13-cb52a6e1164e',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('4158f443-e126-5c4c-844d-13e7ea0294ec',	'07279',	'07279',	'CBAO KEBEMER',	'LOUGA',	'1',	'7d2a3fba-cc49-5042-8f9b-fc845cce9043',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('11c2e392-0733-53c3-86b7-9aff42f69a7d',	'07278',	'07278',	'CBAO LOUGA',	'LOUGA',	'1',	'7d2a3fba-cc49-5042-8f9b-fc845cce9043',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('e3f0efb5-c84c-55d6-9fdf-74af6a5bf7da',	'13222',	'13222',	'CBAO DIAWARA',	'TAMBA',	'1',	'921328dd-f64b-5190-8496-d65345df8ba3',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('5a165d9d-5167-5032-b002-af5798132aef',	'32233',	'32233',	'CBAO BAKEL',	'TAMBA',	'1',	'921328dd-f64b-5190-8496-d65345df8ba3',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('6b5378d8-28a5-581a-9475-55382a7ecd2e',	'42230',	'42230',	'CBAO KIDIRA',	'TAMBA',	'1',	'921328dd-f64b-5190-8496-d65345df8ba3',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('210f1a77-0b97-58ee-8190-27dcc933f26c',	'13223',	'13223',	'CBAO THILOGNE',	'OUROSSOGUI',	'1',	'015ac9a3-b968-5fa2-b7ed-3a2b32644745',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('50f9177e-3b59-587f-b821-b62411140308',	'08276',	'08276',	'CBAO OUROSSOGUI',	'OUROSSOGUI',	'1',	'015ac9a3-b968-5fa2-b7ed-3a2b32644745',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('5d0747f4-5dcc-54a2-8486-589be5d395c1',	'13221',	'13221',	'CBAO WAOUNDE',	'MATAM',	'1',	'869f355f-7160-5f3c-8588-e3eeb5d96a99',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('895fdb51-bd32-5648-a3ec-52ab5f29c3ce',	'08274',	'08274',	'CBAO SAINT LOUIS',	'SAINT LOUS',	'1',	'31abea46-4f3b-53c6-a398-92ae3e7290be',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('6f65667e-48fa-5b04-88bc-a9a74c2f8b98',	'08264',	'08264',	'CBAO SAINT LOUIS UGB',	'SAINT LOUS',	'1',	'31abea46-4f3b-53c6-a398-92ae3e7290be',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('04b2b4ae-7d63-5222-8c19-9865e477cf66',	'10218',	'10218',	'CBAO RICHARD TOLL',	'SAINT LOUS',	'1',	'31abea46-4f3b-53c6-a398-92ae3e7290be',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('c15a152b-90a6-52d3-94df-dfe7f4984d40',	'08225',	'08225',	'CBAO NDIOUM',	'SAINT LOUS',	'1',	'31abea46-4f3b-53c6-a398-92ae3e7290be',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('4b6ef662-2e8c-55b9-b9a0-6f599feff6de',	'13220',	'13220',	'CBAO GALOYA',	'SAINT LOUS',	'1',	'31abea46-4f3b-53c6-a398-92ae3e7290be',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('7a81c3fd-1e69-5ebb-878e-cba8e7013b9d',	'02234',	'02234',	'CBAO KAOLACK MEDINA BAYE',	'KAOLACK',	'1',	'ae950616-771f-514f-9e57-819f17cd3a20',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('6570f097-a594-5fc3-858c-1448260ba0bd',	'17236',	'17236',	'CBAO TOUBA GOUYE MBINDE',	'DIOURBEL',	'1',	'60d3b1c3-dc56-5b67-91d5-c4463087b4d8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('e662fca2-49c9-5da0-b94f-f9ce7b5ec886',	'17246',	'17246',	'CBAO TOUBA TALLY NDIOUGA',	'DIOURBEL',	'1',	'60d3b1c3-dc56-5b67-91d5-c4463087b4d8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('378ea14c-9c3c-59d0-9a35-fcb829125be2',	'08274',	'08274B',	'CBAO SAINT LOUIS SORT',	'SAINT LOUS',	'1',	'31abea46-4f3b-53c6-a398-92ae3e7290be',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('de98eae0-9cb3-577a-a821-71ca76496129',	'08275',	'08275',	'CBAO MPAL',	'SAINT LOUS',	'1',	'31abea46-4f3b-53c6-a398-92ae3e7290be',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('88a6221b-3bc2-5998-9497-5544d9da006c',	'01240',	'01240',	'ESPACE CBAO PREMIERE',	'DAKAR',	'1',	'a9aa362b-12cc-50fb-9f19-1c3e165de5d6',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('8b210660-7f94-500b-bff7-780b22bb7516',	'01212',	'01212',	'CBAO CLAIR DE LUNE',	'DAKAR',	'1',	'fc58abdd-f15e-5205-9eb1-6a464d600996',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('fd28bf0d-2e2c-5fda-9bdf-2ae771ea85c4',	'01308',	'01308',	'CBAO MALICK SY',	'DAKAR',	'1',	'e9cc1fbf-0f77-5720-bf81-c194ec3bf2fb',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('b56842eb-1671-5d1d-b52d-f44b6faa88ca',	'01201',	'1201A',	'CENTRE D''AFFAIRE SIEGE',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('9f85a9e9-ad5b-5ee0-9d73-9fa843d216fc',	'01302',	'01302',	'CBAO LEOPOLD SEDAR SENGHOR',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('929a01cf-d827-5063-9174-6b1e7b4f076a',	'01243',	'01243',	'CBAO GOREE JOSEPH NDIAYE',	'DAKAR',	'1',	'ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL),
('884c4ede-6ad7-59ac-9f16-8db1d0aa22ea',	'01202',	'01202',	'CENTRE D''AFFAIRE ZI 1',	'DAKAR',	'1',	'648c45e8-a99d-52fa-a5a8-f9b56dc04145',	'2026-06-23 14:00:56.928773',	'system',	NULL,	NULL,	NULL,	NULL);

DROP TABLE IF EXISTS "convention";
CREATE TABLE "public"."convention" (
    "id" uuid NOT NULL,
    "indice_client" character varying(50) NOT NULL,
    "raison_sociale" character varying(200) NOT NULL,
    "secteur_activite" character varying(150),
    "type_employeur" character varying(20) NOT NULL,
    "credit_config_id" uuid NOT NULL,
    "taux_ht" numeric(6,3) NOT NULL,
    "apport" numeric(5,2),
    "financement" numeric(15,2) NOT NULL,
    "frais_dossier" numeric(5,2) NOT NULL,
    "quotite" numeric(5,2) DEFAULT '33.33' NOT NULL,
    "duree_min" integer NOT NULL,
    "duree_max" integer NOT NULL,
    "date_debut_validite" date NOT NULL,
    "date_fin_validite" date,
    "observations" character varying(1000),
    "statut" character varying(30) DEFAULT 'EN_ATTENTE_VALIDATION' NOT NULL,
    "created_at" timestamp NOT NULL,
    "created_by" character varying(100) NOT NULL,
    "updated_at" timestamp,
    "updated_by" character varying(100),
    "deleted_at" timestamp,
    "deleted_by" character varying(100),
    CONSTRAINT "convention_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

CREATE INDEX idx_conv_indice ON public.convention USING btree (indice_client);

CREATE INDEX idx_conv_statut ON public.convention USING btree (statut);

CREATE INDEX idx_conv_credit_config ON public.convention USING btree (credit_config_id);

INSERT INTO "convention" ("id", "indice_client", "raison_sociale", "secteur_activite", "type_employeur", "credit_config_id", "taux_ht", "apport", "financement", "frais_dossier", "quotite", "duree_min", "duree_max", "date_debut_validite", "date_fin_validite", "observations", "statut", "created_at", "created_by", "updated_at", "updated_by", "deleted_at", "deleted_by") VALUES
('e6380853-23b4-4c0c-a9a0-e4ec756ac927',	'0006829',	'LA SENEGALAISE DE L''AUTOMOBILE',	'Automobile',	'PUBLIC',	'f822ed57-65e0-4cd9-88bb-8f3003dd79a6',	7.000,	NULL,	25000000.00,	1.00,	33.33,	6,	24,	'2026-06-25',	NULL,	'RAS',	'EN_ATTENTE_VALIDATION',	'2026-06-25 09:10:01.07342',	'system',	'2026-06-25 09:10:01.07342',	'system',	NULL,	NULL),
('2f297259-f256-4be6-bf78-145855b827c1',	'0004509',	'SONATEL SA',	'Télécoms',	'PRIVE',	'f822ed57-65e0-4cd9-88bb-8f3003dd79a6',	6.500,	NULL,	25000000.00,	1.00,	33.33,	6,	24,	'2026-06-25',	NULL,	NULL,	'EN_ATTENTE_VALIDATION',	'2026-06-25 09:34:25.478115',	'system',	'2026-06-25 09:34:25.478115',	'system',	NULL,	NULL),
('e4e64f10-b417-44b3-ba68-425f6f6ec4e9',	'0006829',	'LA SENEGALAISE DE L''AUTOMOBILE',	'Automobile',	'PRIVE',	'4a62ac51-2c77-4f26-a5d4-e5e43fca91f8',	14.750,	NULL,	500000.00,	1.00,	33.33,	5,	12,	'2026-06-25',	NULL,	NULL,	'ACTIVE',	'2026-06-25 09:10:51.400699',	'system',	'2026-06-25 09:34:47.160969',	'system',	NULL,	NULL),
('ba6e4a5b-0cbe-4f30-b28b-e4b8fbd10146',	'0004509',	'SONATEL SA',	'Télécoms',	'PRIVE',	'f822ed57-65e0-4cd9-88bb-8f3003dd79a6',	6.000,	NULL,	5000000.00,	1.50,	33.33,	6,	24,	'2026-06-26',	NULL,	NULL,	'EN_ATTENTE_VALIDATION',	'2026-06-25 09:54:20.742081',	'system',	'2026-06-25 09:54:20.742081',	'system',	NULL,	NULL),
('bc761003-f91c-4463-a0bd-4722c97c467e',	'0004509',	'SONATEL SA',	'Télécoms',	'PRIVE',	'f822ed57-65e0-4cd9-88bb-8f3003dd79a6',	6.000,	NULL,	5000000.00,	2.75,	33.33,	6,	24,	'2026-06-26',	NULL,	NULL,	'EN_ATTENTE_VALIDATION',	'2026-06-25 09:54:20.780605',	'system',	'2026-06-25 09:54:20.780605',	'system',	NULL,	NULL);

DROP TABLE IF EXISTS "credit";
CREATE TABLE "public"."credit" (
    "id" uuid NOT NULL,
    "code" character varying(50) NOT NULL,
    "libelle" character varying(150) NOT NULL,
    "created_at" timestamp NOT NULL,
    "created_by" character varying(100) NOT NULL,
    "updated_at" timestamp,
    "updated_by" character varying(100),
    "deleted_at" timestamp,
    "deleted_by" character varying(100),
    CONSTRAINT "credit_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

CREATE UNIQUE INDEX uq_credit_code ON public.credit USING btree (code);

INSERT INTO "credit" ("id", "code", "libelle", "created_at", "created_by", "updated_at", "updated_by", "deleted_at", "deleted_by") VALUES
('7251077a-fcac-488a-a825-5537848f5748',	'407',	'Crédit Conso - court terme',	'2026-06-24 16:41:33.224762',	'system',	'2026-06-24 16:41:33.224762',	'system',	NULL,	NULL),
('e8ed197e-529c-49dc-b5b8-7cb719466cf5',	'417',	'Crédit Conso - moyen terme',	'2026-06-24 16:41:33.246329',	'system',	'2026-06-24 16:41:33.246329',	'system',	NULL,	NULL),
('017a5dd5-f22f-45a1-a8b9-c8f722867b28',	'419',	'Crédit Auto - court terme',	'2026-06-24 16:41:33.247692',	'system',	'2026-06-24 16:41:33.247692',	'system',	NULL,	NULL),
('45be406c-b9f9-4f03-84b6-30ef0a0a87a6',	'409',	'Crédit Auto - moyen terme',	'2026-06-24 16:41:33.248714',	'system',	'2026-06-24 16:41:33.248714',	'system',	NULL,	NULL),
('e1f445ae-685e-4884-868f-00f8314eef27',	'215',	'Crédit Spécial',	'2026-06-24 16:41:33.249709',	'system',	'2026-06-24 16:41:33.249709',	'system',	NULL,	NULL),
('e27aa700-8c54-4654-bd99-206454d91e68',	'516',	'Crédit Am Sa Keur - moyen terme',	'2026-06-24 16:41:33.25123',	'system',	'2026-06-24 16:41:33.25123',	'system',	NULL,	NULL),
('8dd7fcab-4c46-412e-9193-74b2e19b2211',	'526',	'Crédit Am Sa Keur - long terme',	'2026-06-24 16:41:33.252982',	'system',	'2026-06-24 16:41:33.252982',	'system',	NULL,	NULL),
('e4615fab-89bf-4ac5-9bec-1463d6069726',	'443',	'Crédit Acquisition Clé en Main - moyen terme',	'2026-06-24 16:41:33.254199',	'system',	'2026-06-24 16:41:33.254199',	'system',	NULL,	NULL),
('7486253e-8090-407f-9df9-774d96701210',	'423',	'Crédit Acquisition Clé en Main - long terme',	'2026-06-24 16:41:33.255242',	'system',	'2026-06-24 16:41:33.255242',	'system',	NULL,	NULL);

DROP TABLE IF EXISTS "credit_config";
CREATE TABLE "public"."credit_config" (
    "id" uuid NOT NULL,
    "credit_id" uuid NOT NULL,
    "description" character varying(500),
    "statut" character varying(20) DEFAULT 'BROUILLON' NOT NULL,
    "methode_calcul" character varying(30),
    "montant_min" numeric(15,2),
    "montant_max" numeric(15,2),
    "taux_min" numeric(6,3),
    "taux_max" numeric(6,3),
    "duree_min" integer,
    "duree_max" integer,
    "taux_standard" numeric(6,3),
    "code_pays" character varying(3),
    "type_credit_id" uuid,
    "created_at" timestamp NOT NULL,
    "created_by" character varying(100) NOT NULL,
    "updated_at" timestamp,
    "updated_by" character varying(100),
    "deleted_at" timestamp,
    "deleted_by" character varying(100),
    CONSTRAINT "credit_config_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

CREATE UNIQUE INDEX uq_credit_config_credit ON public.credit_config USING btree (credit_id);

CREATE INDEX idx_cc_pays_statut ON public.credit_config USING btree (code_pays, statut);

CREATE INDEX idx_cc_type ON public.credit_config USING btree (type_credit_id);

INSERT INTO "credit_config" ("id", "credit_id", "description", "statut", "methode_calcul", "montant_min", "montant_max", "taux_min", "taux_max", "duree_min", "duree_max", "taux_standard", "code_pays", "type_credit_id", "created_at", "created_by", "updated_at", "updated_by", "deleted_at", "deleted_by") VALUES
('f822ed57-65e0-4cd9-88bb-8f3003dd79a6',	'7251077a-fcac-488a-a825-5537848f5748',	'Credit consommation a court terme',	'ACTIF',	'AMORTISSEMENT_CONSTANT',	100000.00,	25000000.00,	6.900,	12.000,	NULL,	24,	10.000,	'SN',	'8c39c0ae-bedd-40b3-83b2-15f80b355920',	'2026-06-24 16:44:12.301737',	'system',	'2026-06-24 16:44:12.340418',	'system',	NULL,	NULL),
('0b07d750-b90a-4cbc-a6cb-c9fbcf095674',	'e27aa700-8c54-4654-bd99-206454d91e68',	'Credit Immobilier',	'ACTIF',	'AMORTISSEMENT_CONSTANT',	1000000.00,	500000000.00,	7.000,	12.000,	1,	120,	10.000,	'SN',	'28b9435d-f4f1-4007-9a3b-e08b58f02e4e',	'2026-06-24 16:55:32.096748',	'system',	'2026-06-24 16:55:32.127946',	'system',	NULL,	NULL),
('4a62ac51-2c77-4f26-a5d4-e5e43fca91f8',	'e1f445ae-685e-4884-868f-00f8314eef27',	'Credit special pour ...',	'ACTIF',	'AMORTISSEMENT_CONSTANT',	80000.00,	500000.00,	14.000,	14.750,	5,	12,	14.750,	'SN',	'8c39c0ae-bedd-40b3-83b2-15f80b355920',	'2026-06-25 08:33:16.886849',	'system',	'2026-06-25 08:33:43.50406',	'system',	NULL,	NULL);

DROP TABLE IF EXISTS "databasechangelog";
CREATE TABLE "public"."databasechangelog" (
    "id" character varying(255) NOT NULL,
    "author" character varying(255) NOT NULL,
    "filename" character varying(255) NOT NULL,
    "dateexecuted" timestamp NOT NULL,
    "orderexecuted" integer NOT NULL,
    "exectype" character varying(10) NOT NULL,
    "md5sum" character varying(35),
    "description" character varying(255),
    "comments" character varying(255),
    "tag" character varying(255),
    "liquibase" character varying(20),
    "contexts" character varying(255),
    "labels" character varying(255),
    "deployment_id" character varying(10)
) WITH (oids = false);

INSERT INTO "databasechangelog" ("id", "author", "filename", "dateexecuted", "orderexecuted", "exectype", "md5sum", "description", "comments", "tag", "liquibase", "contexts", "labels", "deployment_id") VALUES
('001-create-ref-pays',	'system',	'db/changelog/changes/001-create-ref-pays.xml',	'2026-06-19 11:03:34.999203',	1,	'EXECUTED',	'9:3ff324b76a331c9bf622a3fd8706f0ea',	'createTable tableName=ref_pays; createIndex indexName=idx_pays_actif, tableName=ref_pays',	'',	NULL,	'5.0.2',	NULL,	NULL,	'1867013329'),
('002-create-ref-type-credit',	'system',	'db/changelog/changes/002-create-ref-type-credit.xml',	'2026-06-19 11:03:35.027444',	2,	'EXECUTED',	'9:4e68c244fc3660a8140160a32dca267d',	'createTable tableName=ref_type_credit; createIndex indexName=idx_tc_pays_actif, tableName=ref_type_credit',	'',	NULL,	'5.0.2',	NULL,	NULL,	'1867013329'),
('003-tx-defaut-coef-nullable',	'system',	'db/changelog/changes/003-alter-ref-type-credit-nullable.xml',	'2026-06-19 11:03:35.036273',	3,	'EXECUTED',	'9:2bc6e468aaff533926040317e62f8977',	'dropNotNullConstraint columnName=taux_nominal_defaut, tableName=ref_type_credit; dropNotNullConstraint columnName=coefficient_taxe, tableName=ref_type_credit',	'',	NULL,	'5.0.2',	NULL,	NULL,	'1867013329'),
('004-create-credit',	'system',	'db/changelog/changes/004-create-credit.xml',	'2026-06-19 11:03:35.053038',	4,	'EXECUTED',	'9:8cde9105285488c4b95864ff33d1b14e',	'createTable tableName=credit',	'',	NULL,	'5.0.2',	NULL,	NULL,	'1867013329'),
('005-create-credit-config',	'system',	'db/changelog/changes/005-create-credit-config.xml',	'2026-06-19 11:03:35.082548',	5,	'EXECUTED',	'9:38816ce88d549f94303af3ba5917eca5',	'createTable tableName=credit_config; addForeignKeyConstraint baseTableName=credit_config, constraintName=fk_credit_config_credit, referencedTableName=credit; addForeignKeyConstraint baseTableName=credit_config, constraintName=fk_credit_config_pays...',	'',	NULL,	'5.0.2',	NULL,	NULL,	'1867013329'),
('006-create-convention',	'system',	'db/changelog/changes/006-create-convention.xml',	'2026-06-19 11:03:35.108739',	6,	'EXECUTED',	'9:4fa35f1d764acf8df35844e5238ab650',	'createTable tableName=convention; addForeignKeyConstraint baseTableName=convention, constraintName=fk_convention_credit_config, referencedTableName=credit_config; createIndex indexName=idx_conv_indice, tableName=convention; createIndex indexName=i...',	'',	NULL,	'5.0.2',	NULL,	NULL,	'1867013329'),
('007-create-notification',	'system',	'db/changelog/changes/007-create-notification.xml',	'2026-06-19 11:03:35.12479',	7,	'EXECUTED',	'9:1dbb1e026cf9b7e8d052b4cf725e7ff8',	'createTable tableName=notification; createIndex indexName=idx_notif_destinataire, tableName=notification',	'',	NULL,	'5.0.2',	NULL,	NULL,	'1867013329'),
('008-create-zone',	'system',	'db/changelog/changes/008-create-zone-agence.xml',	'2026-06-23 14:00:56.804953',	8,	'EXECUTED',	'9:84703010e3b40df7253c07462086eb19',	'createTable tableName=zone',	'',	NULL,	'5.0.2',	NULL,	NULL,	'2223254398'),
('008-create-agence',	'system',	'db/changelog/changes/008-create-zone-agence.xml',	'2026-06-23 14:00:56.84118',	9,	'EXECUTED',	'9:067ea7e861e715b8b37278b6c718ff0f',	'createTable tableName=agence; addForeignKeyConstraint baseTableName=agence, constraintName=fk_agence_zone, referencedTableName=zone; createIndex indexName=idx_agence_code, tableName=agence; createIndex indexName=idx_agence_zone, tableName=agence',	'',	NULL,	'5.0.2',	NULL,	NULL,	'2223254398'),
('009-seed-zones',	'system',	'db/changelog/changes/009-seed-zones-agences.xml',	'2026-06-23 14:00:56.907455',	10,	'EXECUTED',	'9:9889254c867dd75443f87175de237ad9',	'insert tableName=zone; insert tableName=zone; insert tableName=zone; insert tableName=zone; insert tableName=zone; insert tableName=zone; insert tableName=zone; insert tableName=zone; insert tableName=zone; insert tableName=zone; insert tableName=...',	'',	NULL,	'5.0.2',	NULL,	NULL,	'2223254398'),
('009-seed-agences',	'system',	'db/changelog/changes/009-seed-zones-agences.xml',	'2026-06-23 14:00:57.176015',	11,	'EXECUTED',	'9:d85cc0687e84bb6040b23d53846272aa',	'insert tableName=agence; insert tableName=agence; insert tableName=agence; insert tableName=agence; insert tableName=agence; insert tableName=agence; insert tableName=agence; insert tableName=agence; insert tableName=agence; insert tableName=agenc...',	'',	NULL,	'5.0.2',	NULL,	NULL,	'2223254398'),
('010-convention-frais-dossier-pourcentage',	'system',	'db/changelog/changes/010-convention-frais-dossier-pourcentage.xml',	'2026-06-25 09:06:30.819027',	12,	'EXECUTED',	'9:97ea4fbc578e39a20634298c880ce6ee',	'delete tableName=convention; modifyDataType columnName=frais_dossier, tableName=convention; addNotNullConstraint columnName=frais_dossier, tableName=convention',	'',	NULL,	'5.0.2',	NULL,	NULL,	'2378388385');

DROP TABLE IF EXISTS "databasechangeloglock";
CREATE TABLE "public"."databasechangeloglock" (
    "id" integer NOT NULL,
    "locked" boolean NOT NULL,
    "lockgranted" timestamp,
    "lockedby" character varying(255),
    CONSTRAINT "databasechangeloglock_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

INSERT INTO "databasechangeloglock" ("id", "locked", "lockgranted", "lockedby") VALUES
(1,	'0',	NULL,	NULL);

DROP TABLE IF EXISTS "notification";
CREATE TABLE "public"."notification" (
    "id" uuid NOT NULL,
    "destinataire_role" character varying(50) NOT NULL,
    "sujet" character varying(200) NOT NULL,
    "message" character varying(1000) NOT NULL,
    "type" character varying(50),
    "reference_id" uuid,
    "statut" character varying(20) DEFAULT 'NON_LUE' NOT NULL,
    "created_at" timestamp NOT NULL,
    "created_by" character varying(100) NOT NULL,
    "updated_at" timestamp,
    "updated_by" character varying(100),
    "deleted_at" timestamp,
    "deleted_by" character varying(100),
    CONSTRAINT "notification_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

CREATE INDEX idx_notif_destinataire ON public.notification USING btree (destinataire_role, statut);

INSERT INTO "notification" ("id", "destinataire_role", "sujet", "message", "type", "reference_id", "statut", "created_at", "created_by", "updated_at", "updated_by", "deleted_at", "deleted_by") VALUES
('06f4595a-6dc8-43f8-a58a-ee0d93f3c806',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — SONATEL SA',	'Une convention pour l''employeur ''SONATEL SA'' (indice EMP001) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'6ac557bf-5e33-4a32-acea-eb6eec649911',	'NON_LUE',	'2026-06-19 11:04:44.093455',	'system',	'2026-06-19 11:04:44.093455',	'system',	NULL,	NULL),
('c1a97f57-2f5d-405d-bf8d-0e33a1ec1cc7',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — CBAO GROUPE ATTIJARIWAFA BANK',	'Une convention pour l''employeur ''CBAO GROUPE ATTIJARIWAFA BANK'' (indice EMP002) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'649283fa-58fe-4364-975c-44e6573ccd79',	'NON_LUE',	'2026-06-19 11:05:00.90656',	'system',	'2026-06-19 11:05:00.90656',	'system',	NULL,	NULL),
('e33a475f-730c-423a-994f-71817c0f4034',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — ETAT DU SENEGAL',	'Une convention pour l''employeur ''ETAT DU SENEGAL'' (indice EMP004) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'09af84f7-7d52-4937-845d-6f77cfe9436b',	'NON_LUE',	'2026-06-19 22:18:16.414217',	'system',	'2026-06-19 22:18:16.414217',	'system',	NULL,	NULL),
('05e2a523-0ceb-44bf-b3bd-b0d1443cdc82',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — GROUPE SUNU',	'Une convention pour l''employeur ''GROUPE SUNU'' (indice EMP005) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'ddbaa503-bfeb-4352-bddc-94c97ff06972',	'NON_LUE',	'2026-06-20 06:27:23.807352',	'system',	'2026-06-20 06:27:23.807352',	'system',	NULL,	NULL),
('c21d986c-0655-4cd5-8bcb-1c9003843e64',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — SENELEC',	'Une convention pour l''employeur ''SENELEC'' (indice EMP003) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'3f0fa8d3-a537-4d98-8d29-6364a00f2d3e',	'NON_LUE',	'2026-06-20 06:53:22.67921',	'system',	'2026-06-20 06:53:22.67921',	'system',	NULL,	NULL),
('2e7a7267-b8f1-4303-98b9-92d50663c686',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — ETAT DU SENEGAL',	'Une convention pour l''employeur ''ETAT DU SENEGAL'' (indice EMP004) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'0d8e1d47-194a-4f68-9f8a-44b2ae34d0d8',	'NON_LUE',	'2026-06-22 07:48:31.209159',	'system',	'2026-06-22 07:48:31.209159',	'system',	NULL,	NULL),
('b81f9ae4-0166-4eb2-9b66-273da65f786d',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — LA SENEGALAISE DE L''AUTOMOBILE',	'Une convention pour l''employeur ''LA SENEGALAISE DE L''AUTOMOBILE'' (indice 0006829) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'5e963f7b-8b2c-406c-84f8-c8b625f98b0a',	'NON_LUE',	'2026-06-24 17:04:03.586755',	'system',	'2026-06-24 17:04:03.586755',	'system',	NULL,	NULL),
('d6df3106-8eb4-42ea-91ed-09cdf1c101af',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — LA SENEGALAISE DE L''AUTOMOBILE',	'Une convention pour l''employeur ''LA SENEGALAISE DE L''AUTOMOBILE'' (indice 0006829) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'e6380853-23b4-4c0c-a9a0-e4ec756ac927',	'NON_LUE',	'2026-06-25 09:10:01.088636',	'system',	'2026-06-25 09:10:01.088636',	'system',	NULL,	NULL),
('86a2b4f6-2ead-4756-a287-ff3a7579f57c',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — LA SENEGALAISE DE L''AUTOMOBILE',	'Une convention pour l''employeur ''LA SENEGALAISE DE L''AUTOMOBILE'' (indice 0006829) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'e4e64f10-b417-44b3-ba68-425f6f6ec4e9',	'NON_LUE',	'2026-06-25 09:10:51.403896',	'system',	'2026-06-25 09:10:51.403896',	'system',	NULL,	NULL),
('bd61326c-c967-48c5-b859-0ef2e962f540',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — SONATEL SA',	'Une convention pour l''employeur ''SONATEL SA'' (indice 0004509) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'2f297259-f256-4be6-bf78-145855b827c1',	'NON_LUE',	'2026-06-25 09:34:25.481882',	'system',	'2026-06-25 09:34:25.481882',	'system',	NULL,	NULL),
('b81405e4-a504-4bbf-9d06-c22ec34b3344',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — SONATEL SA',	'Une convention pour l''employeur ''SONATEL SA'' (indice 0004509) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'ba6e4a5b-0cbe-4f30-b28b-e4b8fbd10146',	'NON_LUE',	'2026-06-25 09:54:20.744088',	'system',	'2026-06-25 09:54:20.744088',	'system',	NULL,	NULL),
('12140399-5bac-413c-afd0-14f8fa379807',	'RESPONSABLE_PLATEFORME',	'Nouvelle convention à valider — SONATEL SA',	'Une convention pour l''employeur ''SONATEL SA'' (indice 0004509) a été soumise et attend votre validation.',	'CONVENTION_SOUMISE',	'bc761003-f91c-4463-a0bd-4722c97c467e',	'NON_LUE',	'2026-06-25 09:54:20.781305',	'system',	'2026-06-25 09:54:20.781305',	'system',	NULL,	NULL);

DROP TABLE IF EXISTS "ref_pays";
CREATE TABLE "public"."ref_pays" (
    "id" uuid NOT NULL,
    "code_pays" character varying(3) NOT NULL,
    "libelle" character varying(100) NOT NULL,
    "devise" character varying(10) NOT NULL,
    "taux_tva" numeric(5,2) NOT NULL,
    "taux_usure_max" numeric(5,2) NOT NULL,
    "actif" boolean DEFAULT true NOT NULL,
    "created_at" timestamp NOT NULL,
    "created_by" character varying(100) NOT NULL,
    "updated_at" timestamp,
    "updated_by" character varying(100),
    "deleted_at" timestamp,
    "deleted_by" character varying(100),
    CONSTRAINT "ref_pays_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

CREATE UNIQUE INDEX uq_pays_code ON public.ref_pays USING btree (code_pays);

CREATE INDEX idx_pays_actif ON public.ref_pays USING btree (actif);

INSERT INTO "ref_pays" ("id", "code_pays", "libelle", "devise", "taux_tva", "taux_usure_max", "actif", "created_at", "created_by", "updated_at", "updated_by", "deleted_at", "deleted_by") VALUES
('b17b14b8-af92-4f71-92da-6ad87dcb70c8',	'SN',	'Sénégal',	'XOF',	18.00,	15.00,	'1',	'2026-06-19 11:04:43.808033',	'system',	'2026-06-19 11:04:43.808033',	'system',	NULL,	NULL),
('ea3d9f3a-c94f-44bc-b5da-4dbf1572d498',	'BF',	'Burkina Fasso',	'XOF',	0.18,	2.00,	'1',	'2026-06-22 12:49:53.90556',	'system',	'2026-06-22 12:49:53.90556',	'system',	NULL,	NULL),
('298c6d7c-b981-4679-8e57-08836f65b87f',	'BJ',	'Benin',	'XOF',	0.18,	2.00,	'1',	'2026-06-22 12:50:02.145148',	'system',	'2026-06-22 12:50:02.145148',	'system',	NULL,	NULL),
('1c7fc070-4ec2-4807-9fe1-390817b8876a',	'NE',	'Niger',	'XOF',	18.00,	2.00,	'1',	'2026-06-22 12:50:09.400602',	'system',	'2026-06-23 13:30:41.475899',	'system',	NULL,	NULL);

DROP TABLE IF EXISTS "ref_type_credit";
CREATE TABLE "public"."ref_type_credit" (
    "id" uuid NOT NULL,
    "code" character varying(50) NOT NULL,
    "code_pays" character varying(3) NOT NULL,
    "libelle" character varying(150) NOT NULL,
    "description" character varying(500),
    "actif" boolean DEFAULT true NOT NULL,
    "montant_min" numeric(15,2) NOT NULL,
    "montant_max" numeric(15,2) NOT NULL,
    "duree_min_mois" integer NOT NULL,
    "duree_max_mois" integer NOT NULL,
    "taux_nominal_min" numeric(6,3) NOT NULL,
    "taux_nominal_max" numeric(6,3) NOT NULL,
    "taux_nominal_defaut" numeric(6,3),
    "coefficient_taxe" numeric(6,3),
    "created_at" timestamp NOT NULL,
    "created_by" character varying(100) NOT NULL,
    "updated_at" timestamp,
    "updated_by" character varying(100),
    "deleted_at" timestamp,
    "deleted_by" character varying(100),
    CONSTRAINT "ref_type_credit_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

CREATE UNIQUE INDEX uq_tc_code ON public.ref_type_credit USING btree (code);

CREATE INDEX idx_tc_pays_actif ON public.ref_type_credit USING btree (code_pays, actif);

INSERT INTO "ref_type_credit" ("id", "code", "code_pays", "libelle", "description", "actif", "montant_min", "montant_max", "duree_min_mois", "duree_max_mois", "taux_nominal_min", "taux_nominal_max", "taux_nominal_defaut", "coefficient_taxe", "created_at", "created_by", "updated_at", "updated_by", "deleted_at", "deleted_by") VALUES
('8c39c0ae-bedd-40b3-83b2-15f80b355920',	'CRED_CONSO_SN',	'SN',	'Credit Consommation',	NULL,	'1',	100000.00,	25000000.00,	6,	120,	6.900,	12.000,	NULL,	NULL,	'2026-06-22 23:46:07.501691',	'system',	'2026-06-24 16:26:12.2973',	'system',	NULL,	NULL),
('28b9435d-f4f1-4007-9a3b-e08b58f02e4e',	'CREDIT_IMMO_SN',	'SN',	'Crédit Immobiblier',	NULL,	'1',	1000000.00,	500000000.00,	6,	240,	7.500,	10.000,	NULL,	NULL,	'2026-06-22 07:46:36.117296',	'system',	'2026-06-24 16:27:32.296822',	'system',	NULL,	NULL);

DROP TABLE IF EXISTS "zone";
CREATE TABLE "public"."zone" (
    "id" uuid NOT NULL,
    "libelle" character varying(100) NOT NULL,
    "actif" boolean DEFAULT true NOT NULL,
    "created_at" timestamp NOT NULL,
    "created_by" character varying(100) NOT NULL,
    "updated_at" timestamp,
    "updated_by" character varying(100),
    "deleted_at" timestamp,
    "deleted_by" character varying(100),
    CONSTRAINT "zone_pkey" PRIMARY KEY ("id")
) WITH (oids = false);

CREATE UNIQUE INDEX uq_zone_libelle ON public.zone USING btree (libelle);

INSERT INTO "zone" ("id", "libelle", "actif", "created_at", "created_by", "updated_at", "updated_by", "deleted_at", "deleted_by") VALUES
('ea6d146e-179a-54e9-ba1e-55870e14757c',	'COLOBANE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('e9cc1fbf-0f77-5720-bf81-c194ec3bf2fb',	'MEDINA',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('ab60a44a-ddd6-5fe0-a4f0-bc5b514e9dc8',	'PLATEAU',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('648c45e8-a99d-52fa-a5a8-f9b56dc04145',	'ZONE INDUSTRIELLE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('6eca53b2-c59f-59c2-a396-1ad6b1679b09',	'CAMBERENE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('efd9109d-068e-5bd1-8ee1-19380d4f5f05',	'GRAND MEDINE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('f0cc6f71-e21b-5a4e-a5ab-bec5c098cdb0',	'GUEDIAWAYE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('11735b4d-8707-5636-b6cf-bc395dca7b10',	'KEUR MASSAR',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('4eef44aa-12f7-52dd-8da7-9f6a0bf3f1ca',	'PARCELLES ASSAINIES',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('7163e290-9ec5-5f34-8533-9ac5dacb98a6',	'PIKINE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('3bbcee36-f029-5263-bdbe-d3ea4d0bff73',	'RUFISQUE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('0d021d44-c98b-543f-815c-0cc4f7afa440',	'CASTOR',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('fc58abdd-f15e-5205-9eb1-6a464d600996',	'FANN',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('ed4f1137-456b-5dc8-856a-aa95d57abedd',	'FOIRE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('848715f9-0b6b-5386-87cc-7e29830f2f69',	'HLM',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('0cbf73ce-aab1-559b-998a-45d935ad03de',	'KEUR GORGUI',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('1cefa969-1e5f-5654-9af5-86e198df9e1c',	'LIBERTE 3',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('dd92ba57-15c9-5cab-bc90-c21974ac9e3c',	'MARISTE',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('03038e1a-996e-5dd2-86b2-4cc1f3f30868',	'NGOR',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('966f841c-7a9a-5fd0-9536-ed3ab11106ab',	'POINT E',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('d109c1e0-cbe7-55ae-b795-4d1589555a0d',	'SACRE CŒUR',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('6e216fae-0e93-516f-be19-0b1faf9cc48d',	'VDN',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('39fdfd02-b5ae-558c-bc3d-36d8ee91ea2a',	'YOFF',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('ae950616-771f-514f-9e57-819f17cd3a20',	'KAOLACK',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('60d3b1c3-dc56-5b67-91d5-c4463087b4d8',	'DIOURBEL',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('fd1aacfe-3871-5d4d-96ae-c22a9ab81224',	'FATICK',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('e70c08af-594c-5e02-9e09-0db5b2a7a1c8',	'ZIGUINCHOR',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('43f54166-e245-5c54-9f68-72d590e594c5',	'KEDOUGOU',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('1cbec643-a48e-5457-bcb6-eed7af567441',	'KOLDA',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('921328dd-f64b-5190-8496-d65345df8ba3',	'TAMBA',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('3ad6e8e2-94f0-54c6-9d13-cb52a6e1164e',	'THIES',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('7d2a3fba-cc49-5042-8f9b-fc845cce9043',	'LOUGA',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('015ac9a3-b968-5fa2-b7ed-3a2b32644745',	'OUROSSOGUI',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('869f355f-7160-5f3c-8588-e3eeb5d96a99',	'MATAM',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('31abea46-4f3b-53c6-a398-92ae3e7290be',	'SAINT LOUS',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL),
('a9aa362b-12cc-50fb-9f19-1c3e165de5d6',	'ALMADIES',	'1',	'2026-06-23 14:00:56.864511',	'system',	NULL,	NULL,	NULL,	NULL);

ALTER TABLE ONLY "public"."agence" ADD CONSTRAINT "fk_agence_zone" FOREIGN KEY (zone_id) REFERENCES zone(id) NOT DEFERRABLE;

ALTER TABLE ONLY "public"."convention" ADD CONSTRAINT "fk_convention_credit_config" FOREIGN KEY (credit_config_id) REFERENCES credit_config(id) NOT DEFERRABLE;

ALTER TABLE ONLY "public"."credit_config" ADD CONSTRAINT "fk_credit_config_credit" FOREIGN KEY (credit_id) REFERENCES credit(id) NOT DEFERRABLE;
ALTER TABLE ONLY "public"."credit_config" ADD CONSTRAINT "fk_credit_config_pays" FOREIGN KEY (code_pays) REFERENCES ref_pays(code_pays) NOT DEFERRABLE;
ALTER TABLE ONLY "public"."credit_config" ADD CONSTRAINT "fk_credit_config_type" FOREIGN KEY (type_credit_id) REFERENCES ref_type_credit(id) NOT DEFERRABLE;

ALTER TABLE ONLY "public"."ref_type_credit" ADD CONSTRAINT "fk_tc_pays" FOREIGN KEY (code_pays) REFERENCES ref_pays(code_pays) NOT DEFERRABLE;

-- 2026-06-29 14:54:11 UTC