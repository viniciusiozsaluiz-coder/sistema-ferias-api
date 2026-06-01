INSERT INTO funcionarios (id, nome, matricula, cargo, data_admissao, ativo) VALUES
(1, 'Joao Silva', '1001', 'Motorista', '2023-01-10', true),
(2, 'Maria Souza', '1002', 'Analista Operacional', '2022-05-15', true),
(3, 'Carlos Oliveira', '1003', 'Assistente Administrativo', '2024-03-01', true);

INSERT INTO ferias (id, funcionario_id, data_inicio, data_fim, status, observacao) VALUES
(1, 1, '2026-07-01', '2026-07-15', 'AGENDADA', 'Primeiro periodo de ferias'),
(2, 2, '2026-06-10', '2026-06-25', 'AGENDADA', 'Ferias programadas');
