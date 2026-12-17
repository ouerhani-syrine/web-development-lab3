-- À exécuter après la création des tables et seulement sur une base de TP vide.
INSERT INTO engineers(id,full_name,team,monthly_token_limit,active) VALUES
(1,'Nour Ben Salem','Platform',10000,true),
(2,'Yassine Trabelsi','Data',16000,true),
(3,'Meriem Jlassi','Security',8000,true);
INSERT INTO llm_models(id,provider,model_name,active) VALUES
(1,'OpenAI','ChatGPT',true),(2,'Anthropic','Claude',true),(3,'DeepSeek','DeepSeek',true);
INSERT INTO engineer_models(engineer_id,model_id) VALUES
(1,1),(1,2),(2,2),(3,3),(3,2);
INSERT INTO usage_logs(engineer_id,model_id,input_tokens,output_tokens,purpose,used_at) VALUES
(1,1,4000,1000,'Code review',NOW()),
(1,2,1500,500,'Documentation',NOW()),
(2,2,3000,1000,'Log analysis',NOW()),
(3,3,3000,1000,'Security audit',NOW()),
(3,2,3000,1000,'Incident summary',NOW());
-- Après insertion de ces données, Nour a 7 000 tokens. Le POST de test de 1 500
-- tokens supplémentaires doit donner 8 500 / 10 000, soit 85 %.
