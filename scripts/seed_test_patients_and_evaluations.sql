-- ============================================================================
-- Seed de datos de prueba: 15 pacientes y 45 evaluaciones (3 por paciente)
-- Usuario objetivo: 7ee37772-ae4d-4499-af89-5bfb8d649458
-- Motor: PostgreSQL (idempotente mediante ON CONFLICT DO NOTHING)
-- ============================================================================

BEGIN;

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM users WHERE uuid = '7ee37772-ae4d-4499-af89-5bfb8d649458'::uuid
    ) THEN
        RAISE EXCEPTION 'No existe el usuario con uuid 7ee37772-ae4d-4499-af89-5bfb8d649458 en la tabla users.';
    END IF;
END $$;

-- ----------------------------------------------------------------------------
-- 1. 15 Pacientes de prueba (edades diversas: primera infancia, escolares,
--    adolescentes y adultos)
-- ----------------------------------------------------------------------------
INSERT INTO patients (
    id, user_uuid, first_name, last_name, full_name, birth_date, sex,
    education, informant_name, informant_relationship, institution,
    created_at, updated_at, deleted_at
) VALUES
    -- 1. Primera infancia (2 años)
    ('11111111-0001-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Mateo Alejandro', 'Mendoza Ruiz', 'Mateo Alejandro Mendoza Ruiz', '2025-01-15', 'Masculino',
     'Educación inicial', 'Carla Ruiz', 'Madre', 'Centro Infantil Pequeños Pasos',
     NOW() - INTERVAL '45 days', NOW() - INTERVAL '45 days', NULL),

    -- 2. Primera infancia (2 años)
    ('11111111-0002-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Sofía Valentina', 'Castillo Vera', 'Sofía Valentina Castillo Vera', '2024-10-20', 'Femenino',
     'Educación inicial', 'Andrea Vera', 'Madre', 'Guardería Arcoíris',
     NOW() - INTERVAL '42 days', NOW() - INTERVAL '42 days', NULL),

    -- 3. Preescolar (5 años)
    ('11111111-0003-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Lucas Sebastián', 'Paredes Mora', 'Lucas Sebastián Paredes Mora', '2021-08-10', 'Masculino',
     'Educación inicial', 'Jorge Paredes', 'Padre', 'Unidad Educativa San Gabriel',
     NOW() - INTERVAL '40 days', NOW() - INTERVAL '40 days', NULL),

    -- 4. Escolar femenino (7 años)
    ('11111111-0004-4000-8000-000000000004', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Camila Lucía', 'Ortega Salazar', 'Camila Lucía Ortega Salazar', '2019-06-12', 'Femenino',
     'Educación básica', 'Patricia Salazar', 'Madre', 'Escuela Fiscal República de Chile',
     NOW() - INTERVAL '38 days', NOW() - INTERVAL '38 days', NULL),

    -- 5. Escolar masculino (8 años)
    ('11111111-0005-4000-8000-000000000005', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Nicolás Emiliano', 'Vargas León', 'Nicolás Emiliano Vargas León', '2018-04-05', 'Masculino',
     'Educación básica', 'Mónica León', 'Madre', 'Unidad Educativa La Salle',
     NOW() - INTERVAL '36 days', NOW() - INTERVAL '36 days', NULL),

    -- 6. Escolar femenino (10 años)
    ('11111111-0006-4000-8000-000000000006', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Isabella Fernanda', 'Ríos Cedeño', 'Isabella Fernanda Ríos Cedeño', '2016-09-18', 'Femenino',
     'Educación básica', 'Lucía Cedeño', 'Madre', 'Colegio Particular Los Pinos',
     NOW() - INTERVAL '34 days', NOW() - INTERVAL '34 days', NULL),

    -- 7. Escolar masculino (11 años)
    ('11111111-0007-4000-8000-000000000007', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Diego Andrés', 'Navarro Flores', 'Diego Andrés Navarro Flores', '2015-05-22', 'Masculino',
     'Educación básica', 'Roberto Navarro', 'Padre', 'Unidad Educativa Central',
     NOW() - INTERVAL '31 days', NOW() - INTERVAL '31 days', NULL),

    -- 8. Adolescente femenino (13 años)
    ('11111111-0008-4000-8000-000000000008', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Martina Belén', 'Herrera Castro', 'Martina Belén Herrera Castro', '2013-07-03', 'Femenino',
     'Educación básica', 'Verónica Castro', 'Madre', 'Colegio Nacional 24 de Mayo',
     NOW() - INTERVAL '28 days', NOW() - INTERVAL '28 days', NULL),

    -- 9. Adolescente masculino (14 años)
    ('11111111-0009-4000-8000-000000000009', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Joaquín Gabriel', 'Sánchez Molina', 'Joaquín Gabriel Sánchez Molina', '2012-03-14', 'Masculino',
     'Bachillerato', 'Elena Molina', 'Madre', 'Colegio Técnico Salesiano',
     NOW() - INTERVAL '25 days', NOW() - INTERVAL '25 days', NULL),

    -- 10. Adolescente femenino (15 años)
    ('11111111-0010-4000-8000-000000000010', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Antonella Sofía', 'Delgado Reyes', 'Antonella Sofía Delgado Reyes', '2011-08-27', 'Femenino',
     'Bachillerato', 'Gabriela Reyes', 'Madre', 'Unidad Educativa Sagrados Corazones',
     NOW() - INTERVAL '22 days', NOW() - INTERVAL '22 days', NULL),

    -- 11. Adolescente masculino (16 años)
    ('11111111-0011-4000-8000-000000000011', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Samuel David', 'Guerrero Peña', 'Samuel David Guerrero Peña', '2010-02-19', 'Masculino',
     'Bachillerato', 'Fernando Guerrero', 'Padre', 'Colegio Mejía',
     NOW() - INTERVAL '19 days', NOW() - INTERVAL '19 days', NULL),

    -- 12. Adulta joven (20 años)
    ('11111111-0012-4000-8000-000000000012', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Valeria Alejandra', 'Torres Espinoza', 'Valeria Alejandra Torres Espinoza', '2006-05-11', 'Femenino',
     'Educación superior', NULL, NULL, 'Universidad Central del Ecuador',
     NOW() - INTERVAL '16 days', NOW() - INTERVAL '16 days', NULL),

    -- 13. Adulto joven (23 años)
    ('11111111-0013-4000-8000-000000000013', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Andrés Felipe', 'Morales Vega', 'Andrés Felipe Morales Vega', '2003-09-29', 'Masculino',
     'Educación superior', NULL, NULL, 'Escuela Politécnica Nacional',
     NOW() - INTERVAL '12 days', NOW() - INTERVAL '12 days', NULL),

    -- 14. Adulta (27 años)
    ('11111111-0014-4000-8000-000000000014', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Daniela Estefanía', 'Romero Aguilar', 'Daniela Estefanía Romero Aguilar', '1999-11-07', 'Femenino',
     'Posgrado', NULL, NULL, 'Consulta Privada',
     NOW() - INTERVAL '8 days', NOW() - INTERVAL '8 days', NULL),

    -- 15. Adulto (31 años)
    ('11111111-0015-4000-8000-000000000015', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     'Carlos Eduardo', 'Jiménez Andrade', 'Carlos Eduardo Jiménez Andrade', '1995-04-23', 'Masculino',
     'Educación superior', NULL, NULL, 'Consulta Privada',
     NOW() - INTERVAL '4 days', NOW() - INTERVAL '4 days', NULL)
ON CONFLICT (id) DO NOTHING;

-- ----------------------------------------------------------------------------
-- 2. 45 Evaluaciones de prueba (3 por cada paciente, acordes a edad y perfil)
-- ----------------------------------------------------------------------------
INSERT INTO evaluations (
    id, user_uuid, patient_id, prueba_id, prueba_version, prueba_short_name, prueba_title,
    age_years, age_months, context_json, answers_json, result_summary_json, notes, created_at
) VALUES
    -- Paciente 1: Mateo Alejandro Mendoza Ruiz (2 años)
    ('22222222-0001-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0001-4000-8000-000000000001', 'm-chat', 1, 'M-CHAT-R/F',
     'Cuestionario de Detección del Autismo en Niños Pequeños (M-CHAT-R/F)',
     1, 11, '{"informantRelationship":"Madre","totalMonths":23}'::jsonb,
     '{"1":1,"2":0,"3":1,"4":1,"5":0,"6":1,"7":0,"8":1,"9":1,"10":1,"11":1,"12":0,"13":1,"14":1,"15":1,"16":1,"17":1,"18":1,"19":1,"20":1}'::jsonb,
     '{"totalScore":2,"riskLevel":"Bajo","requiresFollowUp":false}'::jsonb,
     'Cribado inicial en control pediátrico; se sugiere reevaluación a los 24 meses.', NOW() - INTERVAL '44 days'),

    ('22222222-0001-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0001-4000-8000-000000000001', 'cars', 1, 'CARS-2 / CARS-2 HF',
     'Escala de Valoración del Autismo Infantil (CARS / CARS-2 y CARS-2 HF)',
     2, 0, '{"version":"st","iq":95,"ageGroup":"children"}'::jsonb,
     '{"1":2,"2":1.5,"3":2,"4":1.5,"5":2,"6":2,"7":1.5,"8":1.5,"9":2,"10":1.5,"11":2,"12":2,"13":1.5,"14":1.5,"15":2}'::jsonb,
     '{"totalScore":26.5,"severity":"Sin síntomas o mínimos"}'::jsonb,
     'Observación en sesión de juego libre con la madre.', NOW() - INTERVAL '28 days'),

    ('22222222-0001-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0001-4000-8000-000000000001', 'm-chat', 1, 'M-CHAT-R/F',
     'Cuestionario de Detección del Autismo en Niños Pequeños (M-CHAT-R/F)',
     2, 0, '{"informantRelationship":"Madre","totalMonths":24}'::jsonb,
     '{"1":1,"2":0,"3":1,"4":1,"5":0,"6":1,"7":1,"8":1,"9":1,"10":1,"11":1,"12":0,"13":1,"14":1,"15":1,"16":1,"17":1,"18":1,"19":1,"20":1}'::jsonb,
     '{"totalScore":1,"riskLevel":"Bajo","requiresFollowUp":false}'::jsonb,
     'Reevaluación a los 24 meses con evolución favorable en atención conjunta.', NOW() - INTERVAL '10 days'),

    -- Paciente 2: Sofía Valentina Castillo Vera (2 años)
    ('22222222-0002-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0002-4000-8000-000000000002', 'm-chat', 1, 'M-CHAT-R/F',
     'Cuestionario de Detección del Autismo en Niños Pequeños (M-CHAT-R/F)',
     2, 2, '{"informantRelationship":"Madre","totalMonths":26}'::jsonb,
     '{"1":0,"2":1,"3":0,"4":1,"5":1,"6":0,"7":0,"8":1,"9":0,"10":1,"11":1,"12":1,"13":1,"14":0,"15":1,"16":1,"17":1,"18":1,"19":1,"20":1}'::jsonb,
     '{"totalScore":6,"riskLevel":"Medio","requiresFollowUp":true}'::jsonb,
     'Se aplica entrevista de seguimiento para ítems de riesgo.', NOW() - INTERVAL '40 days'),

    ('22222222-0002-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0002-4000-8000-000000000002', 'cars', 1, 'CARS-2 / CARS-2 HF',
     'Escala de Valoración del Autismo Infantil (CARS / CARS-2 y CARS-2 HF)',
     2, 2, '{"version":"st","iq":90,"ageGroup":"children"}'::jsonb,
     '{"1":2.5,"2":2,"3":2.5,"4":2,"5":2.5,"6":2,"7":2.5,"8":2,"9":2,"10":2,"11":2.5,"12":2.5,"13":2,"14":2,"15":2.5}'::jsonb,
     '{"totalScore":33.5,"severity":"Leve a moderado"}'::jsonb,
     'Requiere estimulación temprana en comunicación social.', NOW() - INTERVAL '25 days'),

    ('22222222-0002-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0002-4000-8000-000000000002', 'm-chat', 1, 'M-CHAT-R/F',
     'Cuestionario de Detección del Autismo en Niños Pequeños (M-CHAT-R/F)',
     2, 3, '{"informantRelationship":"Madre","totalMonths":27}'::jsonb,
     '{"1":1,"2":0,"3":0,"4":1,"5":1,"6":0,"7":1,"8":1,"9":1,"10":1,"11":1,"12":0,"13":1,"14":1,"15":1,"16":1,"17":1,"18":1,"19":1,"20":1}'::jsonb,
     '{"totalScore":3,"riskLevel":"Medio","requiresFollowUp":true}'::jsonb,
     'Mejoría en contacto visual tras inicio de terapia.', NOW() - INTERVAL '7 days'),

    -- Paciente 3: Lucas Sebastián Paredes Mora (5 años)
    ('22222222-0003-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0003-4000-8000-000000000003', 'scq', 1, 'SCQ',
     'Cuestionario de Comunicación Social (SCQ — Formas A y B)',
     5, 4, '{"form":"A","informantRelationship":"Padre","severeIntellectualDisability":"No"}'::jsonb,
     '{"1":1,"2":1,"3":0,"4":1,"5":0,"6":1,"7":0,"8":1,"9":1,"10":0,"11":1,"12":1,"13":0,"14":1,"15":1}'::jsonb,
     '{"totalScore":16,"cutoff":15,"level":"Sobre punto de corte estándar"}'::jsonb,
     'Forma A (Toda la vida) respondida por el padre.', NOW() - INTERVAL '38 days'),

    ('22222222-0003-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0003-4000-8000-000000000003', 'perfil-sensorial-nino', 1, 'Perfil Sensorial-2',
     'Perfil Sensorial-2 Niño (3:0 a 14:11 años)',
     5, 4, '{"informantRelationship":"Padre"}'::jsonb,
     '{"1":4,"2":3,"3":5,"4":4,"5":2,"6":3,"7":4,"8":3,"9":2,"10":4}'::jsonb,
     '{"quadrants":{"SE":"Más que los demás","EV":"Más que los demás","BU":"Como los demás","RG":"Como los demás"}}'::jsonb,
     'Alta sensibilidad auditiva ante ruidos inesperados.', NOW() - INTERVAL '22 days'),

    ('22222222-0003-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0003-4000-8000-000000000003', 'idea', 1, 'I.D.E.A.',
     'Inventario de Espectro Autista (I.D.E.A.)',
     5, 5, '{"informantRelationship":"Padre","institution":"Unidad Educativa San Gabriel"}'::jsonb,
     '{"1":4,"2":4,"3":2,"4":4,"5":2,"6":2,"7":4,"8":2,"9":2,"10":2,"11":2,"12":2}'::jsonb,
     '{"totalScore":32,"level":"Nivel 3 — Afectación leve"}'::jsonb,
     'Buena respuesta a apoyos visuales en aula.', NOW() - INTERVAL '9 days'),

    -- Paciente 4: Camila Lucía Ortega Salazar (7 años)
    ('22222222-0004-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0004-4000-8000-000000000004', 'assq-girl', 1, 'ASSQ / ASSQ-GIRL',
     'Cuestionario de Cribado del Espectro Autista (ASSQ y ASSQ-GIRL)',
     7, 6, '{"sex":"Femenino","informantRelationship":"Madre","informantType":"parents"}'::jsonb,
     '{"1":2,"2":1,"3":2,"4":1,"5":2,"6":1,"28":2,"29":2,"30":1,"31":2,"32":1}'::jsonb,
     '{"originalScore":21,"girlScore":16,"totalScore":37,"level":"Sospecha clínica alta"}'::jsonb,
     'Se observa camuflaje social en entorno escolar.', NOW() - INTERVAL '35 days'),

    ('22222222-0004-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0004-4000-8000-000000000004', 'srs2-adultos', 1, 'SRS-2',
     'Escala de Responsividad Social (SRS-2)',
     7, 6, '{"mode":"other","sex":"Femenino","norm":"school_female"}'::jsonb,
     '{"1":3,"2":2,"3":3,"4":2,"5":3,"6":2,"7":3,"8":2,"9":3,"10":2}'::jsonb,
     '{"rawScore":74,"level":"Rango moderado"}'::jsonb,
     'Baremo escolar femenino aplicado mediante madre.', NOW() - INTERVAL '20 days'),

    ('22222222-0004-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0004-4000-8000-000000000004', 'perfil-sensorial-nino', 1, 'Perfil Sensorial-2',
     'Perfil Sensorial-2 Niño (3:0 a 14:11 años)',
     7, 7, '{"informantRelationship":"Madre"}'::jsonb,
     '{"1":4,"2":4,"3":3,"4":5,"5":3,"6":4,"7":2,"8":3,"9":4,"10":3}'::jsonb,
     '{"quadrants":{"SE":"Mucho más que los demás","EV":"Más que los demás"}}'::jsonb,
     'Sensibilidad táctil marcada con etiquetas de ropa.', NOW() - INTERVAL '6 days'),

    -- Paciente 5: Nicolás Emiliano Vargas León (8 años)
    ('22222222-0005-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0005-4000-8000-000000000005', 'cars', 1, 'CARS-2 / CARS-2 HF',
     'Escala de Valoración del Autismo Infantil (CARS / CARS-2 y CARS-2 HF)',
     8, 8, '{"version":"hf","iq":108,"ageGroup":"children"}'::jsonb,
     '{"1":2.5,"2":2,"3":2,"4":2.5,"5":2,"6":2,"7":1.5,"8":2,"9":2,"10":2.5,"11":2,"12":1.5,"13":2,"14":2,"15":2.5}'::jsonb,
     '{"totalScore":31,"severity":"Leve a moderado (CARS-2 HF)"}'::jsonb,
     'Versión Alto Funcionamiento seleccionada automáticamente (CI >= 80).', NOW() - INTERVAL '33 days'),

    ('22222222-0005-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0005-4000-8000-000000000005', 'scq', 1, 'SCQ',
     'Cuestionario de Comunicación Social (SCQ — Formas A y B)',
     8, 8, '{"form":"B","informantRelationship":"Madre","severeIntellectualDisability":"No"}'::jsonb,
     '{"1":1,"2":0,"3":1,"4":0,"5":1,"6":1,"7":0,"8":1,"9":0,"10":1,"11":1,"12":0}'::jsonb,
     '{"totalScore":13,"level":"Seguimiento trimestral — debajo de corte"}'::jsonb,
     'Forma B (Situación actual) para control de intervención.', NOW() - INTERVAL '19 days'),

    ('22222222-0005-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0005-4000-8000-000000000005', 'assq-girl', 1, 'ASSQ / ASSQ-GIRL',
     'Cuestionario de Cribado del Espectro Autista (ASSQ y ASSQ-GIRL)',
     8, 9, '{"sex":"Masculino","informantRelationship":"Madre","informantType":"parents"}'::jsonb,
     '{"1":2,"2":1,"3":2,"4":1,"5":1,"6":2,"7":1,"8":1,"9":2,"10":1}'::jsonb,
     '{"originalScore":18,"level":"Cerca del punto de corte padres (19)"}'::jsonb,
     'Se aplicó únicamente el módulo ASSQ Original (27 ítems).', NOW() - INTERVAL '5 days'),

    -- Paciente 6: Isabella Fernanda Ríos Cedeño (10 años)
    ('22222222-0006-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0006-4000-8000-000000000006', 'assq-girl', 1, 'ASSQ / ASSQ-GIRL',
     'Cuestionario de Cribado del Espectro Autista (ASSQ y ASSQ-GIRL)',
     10, 3, '{"sex":"Femenino","informantRelationship":"Madre","informantType":"parents"}'::jsonb,
     '{"1":2,"2":2,"3":1,"28":2,"29":2,"30":2,"31":1,"32":2,"33":2}'::jsonb,
     '{"originalScore":20,"girlScore":19,"totalScore":39,"level":"Significativo"}'::jsonb,
     'Intereses intensos en literatura y animales; fatiga post-escolar.', NOW() - INTERVAL '32 days'),

    ('22222222-0006-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0006-4000-8000-000000000006', 'idea', 1, 'I.D.E.A.',
     'Inventario de Espectro Autista (I.D.E.A.)',
     10, 3, '{"informantRelationship":"Madre","institution":"Colegio Particular Los Pinos"}'::jsonb,
     '{"1":2,"2":2,"3":2,"4":2,"5":0,"6":2,"7":2,"8":2,"9":2,"10":2,"11":2,"12":0}'::jsonb,
     '{"totalScore":20,"level":"Afectación muy leve"}'::jsonb,
     'Perfil compatible con altas capacidades de compensación.', NOW() - INTERVAL '18 days'),

    ('22222222-0006-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0006-4000-8000-000000000006', 'perfil-sensorial-nino', 1, 'Perfil Sensorial-2',
     'Perfil Sensorial-2 Niño (3:0 a 14:11 años)',
     10, 4, '{"informantRelationship":"Madre"}'::jsonb,
     '{"1":5,"2":4,"3":4,"4":3,"5":4,"6":3,"7":5,"8":4}'::jsonb,
     '{"quadrants":{"SE":"Mucho más que los demás","EV":"Más que los demás"}}'::jsonb,
     'Se recomiendan audífonos reductores de ruido en espacios concurridos.', NOW() - INTERVAL '4 days'),

    -- Paciente 7: Diego Andrés Navarro Flores (11 años)
    ('22222222-0007-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0007-4000-8000-000000000007', 'scq', 1, 'SCQ',
     'Cuestionario de Comunicación Social (SCQ — Formas A y B)',
     11, 7, '{"form":"A","informantRelationship":"Padre","severeIntellectualDisability":"No"}'::jsonb,
     '{"1":1,"2":1,"3":1,"4":0,"5":1,"6":1,"7":1,"8":1,"9":1,"10":1}'::jsonb,
     '{"totalScore":18,"cutoff":15,"level":"Sobre punto de corte estándar"}'::jsonb,
     'Dificultades en reciprocidad conversacional con pares.', NOW() - INTERVAL '30 days'),

    ('22222222-0007-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0007-4000-8000-000000000007', 'srs2-adultos', 1, 'SRS-2',
     'Escala de Responsividad Social (SRS-2)',
     11, 7, '{"mode":"other","sex":"Masculino","norm":"school_male"}'::jsonb,
     '{"1":2,"2":3,"3":2,"4":3,"5":2,"6":3,"7":2,"8":3,"9":2,"10":2}'::jsonb,
     '{"rawScore":82,"level":"Rango moderado"}'::jsonb,
     'Mayor compromiso en motivación social y flexibilidad.', NOW() - INTERVAL '17 days'),

    ('22222222-0007-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0007-4000-8000-000000000007', 'cars', 1, 'CARS-2 / CARS-2 HF',
     'Escala de Valoración del Autismo Infantil (CARS / CARS-2 y CARS-2 HF)',
     11, 8, '{"version":"hf","iq":102,"ageGroup":"children"}'::jsonb,
     '{"1":2,"2":2,"3":2,"4":2,"5":2.5,"6":2,"7":1.5,"8":2,"9":2,"10":2,"11":2,"12":1.5,"13":2,"14":2,"15":2}'::jsonb,
     '{"totalScore":29.5,"severity":"Leve a moderado (CARS-2 HF)"}'::jsonb,
     'Evaluación complementaria de alto funcionamiento.', NOW() - INTERVAL '3 days'),

    -- Paciente 8: Martina Belén Herrera Castro (13 años)
    ('22222222-0008-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0008-4000-8000-000000000008', 'aq-adolescente', 1, 'AQ-Adolescent',
     'Cociente del Espectro Autista — Adolescentes (AQ-Adolescent)',
     13, 5, '{"sex":"Femenino","informantRelationship":"Madre"}'::jsonb,
     '{"1":4,"2":1,"3":4,"4":1,"5":1,"6":1,"7":1,"8":4,"9":1,"10":4}'::jsonb,
     '{"totalScore":32,"officialCutoff":30,"level":"Positivo sobre corte oficial"}'::jsonb,
     'Puntuación elevada en habilidades sociales y cambio de atención.', NOW() - INTERVAL '27 days'),

    ('22222222-0008-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0008-4000-8000-000000000008', 'gq-asc', 1, 'GQ-ASC',
     'Cuestionario para Niñas y Adolescentes con Condición del Espectro Autista (GQ-ASC)',
     13, 5, '{"sex":"Femenino"}'::jsonb,
     '{"1":4,"2":3,"3":4,"4":4,"5":3,"6":4,"7":3,"8":4,"9":4,"10":3}'::jsonb,
     '{"totalScore":66,"level":"Indicadores elevados de fenotipo femenino"}'::jsonb,
     'Alta presencia de juego imaginativo y camuflaje.', NOW() - INTERVAL '15 days'),

    ('22222222-0008-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0008-4000-8000-000000000008', 'cat-q', 1, 'CAT-Q',
     'Cuestionario de Rasgos de Camuflaje Autista (CAT-Q)',
     13, 6, '{}'::jsonb,
     '{"1":6,"2":5,"3":6,"4":7,"5":5,"6":6,"7":6,"8":5,"9":7,"10":6}'::jsonb,
     '{"totalScore":124,"cutoff":100,"level":"Camuflaje elevado"}'::jsonb,
     'Destaca subescala de enmascaramiento y compensación.', NOW() - INTERVAL '2 days'),

    -- Paciente 9: Joaquín Gabriel Sánchez Molina (14 años)
    ('22222222-0009-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0009-4000-8000-000000000009', 'idr-et', 1, 'IDR-ET',
     'Test de Empatía Multidimensional — IDRlabs (IDR-ET)',
     14, 9, '{"intellectualDisability":"No"}'::jsonb,
     '{"1":2,"2":3,"3":4,"4":2,"5":4,"6":3,"7":4,"8":3,"9":3,"10":4}'::jsonb,
     '{"dimensions":{"ES":64,"EX":58,"EE":61,"EC":52,"AE":66}}'::jsonb,
     'Empatía conductual preservada; menor puntuación en empatía cognitiva.', NOW() - INTERVAL '24 days'),

    ('22222222-0009-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0009-4000-8000-000000000009', 'idr-et-cas', 1, 'Empatía CAS',
     'Test de Empatía Cognitiva, Afectiva y Somática',
     14, 9, '{"intellectualDisability":"No"}'::jsonb,
     '{"1":3,"2":4,"3":2,"4":4,"5":3,"6":3,"7":4,"8":2,"9":3,"10":4}'::jsonb,
     '{"cognitive":55,"affective":68,"somatic":62,"global":61.7}'::jsonb,
     'Perfil balanceado con mayor resonancia afectiva.', NOW() - INTERVAL '14 days'),

    ('22222222-0009-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0009-4000-8000-000000000009', 'aq-adolescente', 1, 'AQ-Adolescent',
     'Cociente del Espectro Autista — Adolescentes (AQ-Adolescent)',
     14, 10, '{"sex":"Masculino","informantRelationship":"Madre"}'::jsonb,
     '{"1":3,"2":2,"3":3,"4":2,"5":1,"6":1,"7":2,"8":3,"9":1,"10":3}'::jsonb,
     '{"totalScore":27,"officialCutoff":30,"extendedCutoff":26,"level":"Zona extendida"}'::jsonb,
     'Se recomienda seguimiento clínico de habilidades sociales.', NOW() - INTERVAL '3 days'),

    -- Paciente 10: Antonella Sofía Delgado Reyes (15 años)
    ('22222222-0010-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0010-4000-8000-000000000010', 'gq-asc', 1, 'GQ-ASC',
     'Cuestionario para Niñas y Adolescentes con Condición del Espectro Autista (GQ-ASC)',
     15, 4, '{"sex":"Femenino"}'::jsonb,
     '{"1":4,"2":4,"3":3,"4":4,"5":4,"6":3,"7":4,"8":4,"9":3,"10":4}'::jsonb,
     '{"totalScore":71,"level":"Alta probabilidad de perfil femenino"}'::jsonb,
     'Reporta agotamiento social en actividades grupales.', NOW() - INTERVAL '21 days'),

    ('22222222-0010-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0010-4000-8000-000000000010', 'cat-q', 1, 'CAT-Q',
     'Cuestionario de Rasgos de Camuflaje Autista (CAT-Q)',
     15, 4, '{}'::jsonb,
     '{"1":7,"2":6,"3":6,"4":7,"5":6,"6":7,"7":6,"8":6,"9":7,"10":6}'::jsonb,
     '{"totalScore":136,"cutoff":100,"level":"Camuflaje muy elevado"}'::jsonb,
     'Ensaya conversaciones antes de asistir a clases.', NOW() - INTERVAL '11 days'),

    ('22222222-0010-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0010-4000-8000-000000000010', 'idr-et', 1, 'IDR-ET',
     'Test de Empatía Multidimensional — IDRlabs (IDR-ET)',
     15, 4, '{"intellectualDisability":"No"}'::jsonb,
     '{"1":2,"2":2,"3":5,"4":3,"5":5,"6":2,"7":5,"8":5,"9":1,"10":5}'::jsonb,
     '{"dimensions":{"ES":78,"EX":82,"EE":85,"EC":60,"AE":74}}'::jsonb,
     'Hipersensibilidad empática emocional.', NOW() - INTERVAL '2 days'),

    -- Paciente 11: Samuel David Guerrero Peña (16 años)
    ('22222222-0011-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0011-4000-8000-000000000011', 'raads-r', 1, 'RAADS-R',
     'Escala de Diagnóstico de Autismo y Asperger de Ritvo Revisada (RAADS-R)',
     16, 10, '{}'::jsonb,
     '{"1":2,"2":3,"3":2,"4":3,"5":2,"6":3,"7":2,"8":3,"9":2,"10":3}'::jsonb,
     '{"totalScore":112,"cutoff":65,"level":"Sobre punto de corte (65)"}'::jsonb,
     'Rasgos presentes desde la infancia temprana.', NOW() - INTERVAL '18 days'),

    ('22222222-0011-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0011-4000-8000-000000000011', 'srs2-adultos', 1, 'SRS-2',
     'Escala de Responsividad Social (SRS-2)',
     16, 10, '{"mode":"other","sex":"Masculino","norm":"school_male"}'::jsonb,
     '{"1":3,"2":3,"3":2,"4":3,"5":2,"6":3,"7":2,"8":2,"9":3,"10":2}'::jsonb,
     '{"rawScore":88,"level":"Rango moderado"}'::jsonb,
     'Padre reporta rutinas rígidas y gran foco en programación.', NOW() - INTERVAL '9 days'),

    ('22222222-0011-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0011-4000-8000-000000000011', 'cat-q', 1, 'CAT-Q',
     'Cuestionario de Rasgos de Camuflaje Autista (CAT-Q)',
     16, 10, '{}'::jsonb,
     '{"1":5,"2":5,"3":4,"4":6,"5":5,"6":5,"7":4,"8":5,"9":6,"10":5}'::jsonb,
     '{"totalScore":108,"cutoff":100,"level":"Camuflaje sobre punto de corte"}'::jsonb,
     'Estrategias de compensación en exposiciones escolares.', NOW() - INTERVAL '1 day'),

    -- Paciente 12: Valeria Alejandra Torres Espinoza (20 años)
    ('22222222-0012-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0012-4000-8000-000000000012', 'gq-asc-mujeres', 1, 'GQ-ASC Mujeres',
     'Cuestionario del Espectro Autista para Mujeres Adultas (GQ-ASC)',
     20, 7, '{}'::jsonb,
     '{"1":4,"2":3,"3":4,"4":4,"5":3,"6":4,"7":4,"8":3,"9":4,"10":4}'::jsonb,
     '{"totalScore":64,"cutoff":56,"level":"Positivo sobre corte (56)"}'::jsonb,
     'Consulta por sospecha en edad universitaria.', NOW() - INTERVAL '15 days'),

    ('22222222-0012-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0012-4000-8000-000000000012', 'iri', 1, 'IRI',
     'Índice de Reactividad Interpersonal (IRI)',
     20, 7, '{"sex":"Femenino"}'::jsonb,
     '{"1":4,"2":4,"3":2,"4":1,"5":4,"6":3,"7":1,"8":3,"9":4,"10":3}'::jsonb,
     '{"dimensions":{"TP":17,"FS":24,"PE":26,"MP":18}}'::jsonb,
     'Alta preocupación empática y malestar personal en emergencias.', NOW() - INTERVAL '8 days'),

    ('22222222-0012-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0012-4000-8000-000000000012', 'cat-q', 1, 'CAT-Q',
     'Cuestionario de Rasgos de Camuflaje Autista (CAT-Q)',
     20, 7, '{}'::jsonb,
     '{"1":7,"2":6,"3":7,"4":6,"5":7,"6":6,"7":6,"8":7,"9":6,"10":7}'::jsonb,
     '{"totalScore":141,"cutoff":100,"level":"Camuflaje muy elevado"}'::jsonb,
     'Alto desgaste emocional asociado al camuflaje.', NOW() - INTERVAL '2 days'),

    -- Paciente 13: Andrés Felipe Morales Vega (23 años)
    ('22222222-0013-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0013-4000-8000-000000000013', 'tea-41', 1, 'TEA-41',
     'Cuestionario Exploratorio de Rasgos del Espectro Autista en Adultos (TEA-41)',
     23, 3, '{}'::jsonb,
     '{"1":3,"2":2,"3":3,"4":2,"5":3,"6":2,"7":3,"8":2,"9":3,"10":2}'::jsonb,
     '{"totalScore":84,"level":"Rasgos clínicos significativos"}'::jsonb,
     'Primera entrevista exploratoria en consulta.', NOW() - INTERVAL '11 days'),

    ('22222222-0013-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0013-4000-8000-000000000013', 'raads-r', 1, 'RAADS-R',
     'Escala de Diagnóstico de Autismo y Asperger de Ritvo Revisada (RAADS-R)',
     23, 3, '{}'::jsonb,
     '{"1":2,"2":3,"3":3,"4":2,"5":3,"6":3,"7":2,"8":3,"9":2,"10":3}'::jsonb,
     '{"totalScore":128,"cutoff":65,"level":"Sobre punto de corte (65)"}'::jsonb,
     'Elevado en intereses circunscritos y reactividad sensorial.', NOW() - INTERVAL '6 days'),

    ('22222222-0013-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0013-4000-8000-000000000013', 'iri', 1, 'IRI',
     'Índice de Reactividad Interpersonal (IRI)',
     23, 3, '{"sex":"Masculino"}'::jsonb,
     '{"1":3,"2":3,"3":3,"4":1,"5":2,"6":2,"7":2,"8":3,"9":3,"10":2}'::jsonb,
     '{"dimensions":{"TP":14,"FS":15,"PE":20,"MP":12}}'::jsonb,
     'Preocupación empática dentro de la media; toma de perspectiva ligeramente baja.', NOW() - INTERVAL '1 day'),

    -- Paciente 14: Daniela Estefanía Romero Aguilar (27 años)
    ('22222222-0014-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0014-4000-8000-000000000014', 'gq-asc-mujeres', 1, 'GQ-ASC Mujeres',
     'Cuestionario del Espectro Autista para Mujeres Adultas (GQ-ASC)',
     27, 1, '{}'::jsonb,
     '{"1":4,"2":4,"3":4,"4":3,"5":4,"6":4,"7":3,"8":4,"9":4,"10":3}'::jsonb,
     '{"totalScore":68,"cutoff":56,"level":"Positivo sobre corte (56)"}'::jsonb,
     'Refiere sobrecarga sensorial en oficinas abiertas.', NOW() - INTERVAL '7 days'),

    ('22222222-0014-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0014-4000-8000-000000000014', 'srs2-adultos', 1, 'SRS-2',
     'Escala de Responsividad Social (SRS-2)',
     27, 1, '{"mode":"self","sex":"Femenino","norm":"adult_self"}'::jsonb,
     '{"1":3,"2":2,"3":3,"4":2,"5":3,"6":3,"7":2,"8":2,"9":3,"10":2}'::jsonb,
     '{"rawScore":91,"level":"Rango moderado"}'::jsonb,
     'Modalidad autoinforme adulto.', NOW() - INTERVAL '4 days'),

    ('22222222-0014-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0014-4000-8000-000000000014', 'idr-et-cas', 1, 'Empatía CAS',
     'Test de Empatía Cognitiva, Afectiva y Somática',
     27, 1, '{"intellectualDisability":"No"}'::jsonb,
     '{"1":3,"2":5,"3":4,"4":5,"5":3,"6":4,"7":5,"8":4,"9":4,"10":5}'::jsonb,
     '{"cognitive":62,"affective":81,"somatic":76,"global":73.0}'::jsonb,
     'Alta empatía afectiva y somática.', NOW() - INTERVAL '1 day'),

    -- Paciente 15: Carlos Eduardo Jiménez Andrade (31 años)
    ('22222222-0015-4000-8000-000000000001', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0015-4000-8000-000000000015', 'raads-r', 1, 'RAADS-R',
     'Escala de Diagnóstico de Autismo y Asperger de Ritvo Revisada (RAADS-R)',
     31, 8, '{}'::jsonb,
     '{"1":3,"2":2,"3":3,"4":3,"5":2,"6":3,"7":3,"8":2,"9":3,"10":2}'::jsonb,
     '{"totalScore":134,"cutoff":65,"level":"Sobre punto de corte (65)"}'::jsonb,
     'Evaluación diagnóstica en edad adulta.', NOW() - INTERVAL '4 days'),

    ('22222222-0015-4000-8000-000000000002', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0015-4000-8000-000000000015', 'tea-41', 1, 'TEA-41',
     'Cuestionario Exploratorio de Rasgos del Espectro Autista en Adultos (TEA-41)',
     31, 8, '{}'::jsonb,
     '{"1":3,"2":3,"3":2,"4":3,"5":3,"6":2,"7":3,"8":3,"9":2,"10":3}'::jsonb,
     '{"totalScore":92,"level":"Rasgos clínicos elevados"}'::jsonb,
     'Consistente con resultados de RAADS-R.', NOW() - INTERVAL '2 days'),

    ('22222222-0015-4000-8000-000000000003', '7ee37772-ae4d-4499-af89-5bfb8d649458',
     '11111111-0015-4000-8000-000000000015', 'iri', 1, 'IRI',
     'Índice de Reactividad Interpersonal (IRI)',
     31, 8, '{"sex":"Masculino"}'::jsonb,
     '{"1":2,"2":4,"3":3,"4":1,"5":2,"6":3,"7":2,"8":3,"9":4,"10":3}'::jsonb,
     '{"dimensions":{"TP":13,"FS":12,"PE":21,"MP":15}}'::jsonb,
     'Cierre de batería inicial de tamizaje.', NOW() - INTERVAL '6 hours')
ON CONFLICT (id) DO NOTHING;

COMMIT;
