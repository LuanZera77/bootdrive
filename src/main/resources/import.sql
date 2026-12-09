INSERT INTO carro (id, placa) VALUES (1, 'ABC1234');
INSERT INTO carro (id, placa) VALUES (2, 'XYZ9876');

INSERT INTO infracao (id, descricao, pontos, valor) VALUES (1, 'Excesso de velocidade', 5, 293.47);
INSERT INTO infracao (id, descricao, pontos, valor) VALUES (2, 'Avanço de sinal', 7, 195.23);
INSERT INTO infracao (id, descricao, pontos, valor) VALUES (3, 'Estacionamento irregular', 4, 130.16);

INSERT INTO multa (id, carro_id, infracao_id, ano, cidade, paga, valor_pago, data_pagamento)
VALUES (1, 1, 1, '2024', 'Corumbá', true, 293.47, '2024-05-15');

INSERT INTO multa (id, carro_id, infracao_id, ano, cidade, paga, valor_pago, data_pagamento)
VALUES (2, 1, 2, '2025', 'Campo Grande', false, 0.00, NULL);

INSERT INTO multa (id, carro_id, infracao_id, ano, cidade, paga, valor_pago, data_pagamento)
VALUES (3, 1, 3, '2025', 'Dourados', false, 50.00, '2025-03-10');

INSERT INTO multa (id, carro_id, infracao_id, ano, cidade, paga, valor_pago, data_pagamento)
VALUES (4, 2, 1, '2025', 'Aquidauana', true, 293.47, '2025-02-20');

INSERT INTO multa (id, carro_id, infracao_id, ano, cidade, paga, valor_pago, data_pagamento)
VALUES (5, 2, 3, '2026', 'Três Lagoas', false, 0.00, NULL);