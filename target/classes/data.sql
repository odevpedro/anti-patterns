-- Massa inicial de dados para a Ultimate Bad Coffee API
-- TODO: arrumar depois

-- ============================================================
-- CATEGORIAS
-- ============================================================
INSERT INTO categoria_produto (id, ativo, created_at, updated_at, codigo_interno, nome, descricao) VALUES
(1, true, NOW(), NOW(), 'CAT001', 'Cafes Especiais', 'Cafes especiais e gourmet'),
(2, true, NOW(), NOW(), 'CAT002', 'Bebidas Quentes', 'Bebidas quentes em geral'),
(3, true, NOW(), NOW(), 'CAT003', 'Doces e Sobremesas', 'Doces, bolos e sobremesas'),
(4, true, NOW(), NOW(), 'CAT004', 'Salgados', 'Salgados assados e fritos');

-- ============================================================
-- SUBCATEGORIAS
-- ============================================================
INSERT INTO subcategoria_produto (id, ativo, created_at, updated_at, codigo_interno, nome, descricao, categoria_id) VALUES
(1, true, NOW(), NOW(), 'SUB001', 'Espresso', 'Cafes espresso', 1),
(2, true, NOW(), NOW(), 'SUB002', 'Coados', 'Cafes coados', 1),
(3, true, NOW(), NOW(), 'SUB003', 'Chas', 'Chas diversos', 2),
(4, true, NOW(), NOW(), 'SUB004', 'Bolos', 'Bolos caseiros', 3);

-- ============================================================
-- FORNECEDORES
-- ============================================================
INSERT INTO fornecedor (id, ativo, created_at, updated_at, codigo_interno, nome, cnpj, email, telefone, endereco) VALUES
(1, true, NOW(), NOW(), 'FOR001', 'Café do Brasil Ltda', '12.345.678/0001-90', 'contato@cafedobrasil.com', '11999998888', 'Rua dos Cafezais, 100'),
(2, true, NOW(), NOW(), 'FOR002', 'Leite Fresco S.A.', '98.765.432/0001-10', 'vendas@leitefresco.com', '11888887777', 'Av. das Vacas Felizes, 500'),
(3, true, NOW(), NOW(), 'FOR003', 'Doces da Vila ME', '11.222.333/0001-44', 'contato@docesdavila.com', '11777776666', 'Rua dos Doces, 50'),
(4, true, NOW(), NOW(), 'FOR004', 'Salgados do Zé', '55.666.777/0001-88', 'ze@salgados.com', '11666665555', 'Rua dos Salgados, 200');

-- ============================================================
-- PRODUTOS
-- ============================================================
INSERT INTO produto (id, ativo, created_at, updated_at, codigo_interno, nome, descricao, preco, quantidade_estoque, categoria_id, subcategoria_id, fornecedor_id) VALUES
(1, true, NOW(), NOW(), 'PROD001', 'Espresso Tradicional', 'Cafe espresso tradicional', 6.00, 100, 1, 1, 1),
(2, true, NOW(), NOW(), 'PROD002', 'Cappuccino', 'Cafe cappuccino cremoso', 10.00, 80, 1, 1, 2),
(3, true, NOW(), NOW(), 'PROD003', 'Cha de Camomila', 'Cha de camomila relaxante', 7.00, 60, 2, 3, 2),
(4, true, NOW(), NOW(), 'PROD004', 'Bolo de Cenoura', 'Bolo de cenoura com chocolate', 8.00, 30, 3, 4, 3),
(5, true, NOW(), NOW(), 'PROD005', 'Coxinha', 'Coxinha de frango', 5.00, 50, 4, null, 4),
(6, true, NOW(), NOW(), 'PROD006', 'Latte Macchiato', 'Leite com cafe macchiato', 11.00, 70, 1, 2, 2),
(7, true, NOW(), NOW(), 'PROD007', 'Bolo de Chocolate', 'Bolo de chocolate belga', 9.00, 25, 3, 4, 3),
(8, true, NOW(), NOW(), 'PROD008', 'Empada de Palmito', 'Empada de palmito', 6.50, 40, 4, null, 4);

-- ============================================================
-- INGREDIENTES
-- ============================================================
INSERT INTO ingrediente (id, ativo, created_at, updated_at, codigo_interno, nome, descricao, quantidade_estoque, produto_id) VALUES
(1, true, NOW(), NOW(), 'ING001', 'Cafe em po', 'Po de cafe arábica', 50.0, 1),
(2, true, NOW(), NOW(), 'ING002', 'Leite integral', 'Leite integral fresco', 100.0, 2),
(3, true, NOW(), NOW(), 'ING003', 'Chá de camomila', 'Erva de camomila desidratada', 30.0, 3),
(4, true, NOW(), NOW(), 'ING004', 'Cenoura ralada', 'Cenoura fresca ralada', 20.0, 4),
(5, true, NOW(), NOW(), 'ING005', 'Farinha de trigo', 'Farinha de trigo refinada', 200.0, 4),
(6, true, NOW(), NOW(), 'ING006', 'Frango desfiado', 'Frango temperado desfiado', 40.0, 5),
(7, true, NOW(), NOW(), 'ING007', 'Creme de leite', 'Creme de leite fresco', 60.0, 6),
(8, true, NOW(), NOW(), 'ING008', 'Chocolate belga', 'Chocolate belga meio amargo', 15.0, 7);

-- ============================================================
-- ALERGENOS
-- ============================================================
INSERT INTO alergeno (id, ativo, created_at, updated_at, codigo_interno, nome, descricao, produto_id) VALUES
(1, true, NOW(), NOW(), 'ALG001', 'Gluten', 'Contem gluten', 4),
(2, true, NOW(), NOW(), 'ALG002', 'Lactose', 'Contem lactose', 2),
(3, true, NOW(), NOW(), 'ALG003', 'Gluten', 'Contem gluten', 5),
(4, true, NOW(), NOW(), 'ALG004', 'Lactose', 'Contem lactose', 6);

-- ============================================================
-- LOTES
-- ============================================================
INSERT INTO lote_produto (id, ativo, created_at, updated_at, codigo_interno, numero_lote, data_fabricacao, data_validade, quantidade, produto_id, fornecedor_id) VALUES
(1, true, NOW(), NOW(), 'LOT001', 'LOTE-2024-001', '2024-01-01', '2025-01-01', 100, 1, 1),
(2, true, NOW(), NOW(), 'LOT002', 'LOTE-2024-002', '2024-01-15', '2025-01-15', 80, 2, 2),
(3, true, NOW(), NOW(), 'LOT003', 'LOTE-2024-003', '2024-02-01', '2025-02-01', 60, 3, 2),
(4, true, NOW(), NOW(), 'LOT004', 'LOTE-2024-004', '2024-02-15', '2025-02-15', 30, 4, 3),
(5, true, NOW(), NOW(), 'LOT005', 'LOTE-2024-005', '2024-03-01', '2025-03-01', 50, 5, 4);

-- ============================================================
-- CLIENTES
-- ============================================================
INSERT INTO cliente (id, ativo, created_at, updated_at, codigo_interno, nome, email, cpf, senha, data_nascimento, observacao_interna) VALUES
(1, true, NOW(), NOW(), 'CLI001', 'João Silva', 'joao@email.com', '123.456.789-00', 'senha123', '1990-05-15', 'Cliente VIP - nao mexe'),
(2, true, NOW(), NOW(), 'CLI002', 'Maria Santos', 'maria@email.com', '987.654.321-00', 'senha456', '1995-08-20', null),
(3, true, NOW(), NOW(), 'CLI003', 'Pedro Oliveira', 'pedro@email.com', '111.222.333-44', 'senha789', '1988-12-01', null);

-- ============================================================
-- ENDERECOS
-- ============================================================
INSERT INTO endereco (id, ativo, created_at, updated_at, codigo_interno, logradouro, numero, complemento, bairro, cidade, estado, cep, cliente_id) VALUES
(1, true, NOW(), NOW(), 'END001', 'Rua das Flores', '123', 'Apto 45', 'Centro', 'São Paulo', 'SP', '01001-000', 1),
(2, true, NOW(), NOW(), 'END002', 'Av Paulista', '1000', null, 'Bela Vista', 'São Paulo', 'SP', '01310-000', 2),
(3, true, NOW(), NOW(), 'END003', 'Rua XV de Novembro', '500', 'Casa', 'Centro', 'Campinas', 'SP', '13010-000', 3);

-- ============================================================
-- TELEFONES
-- ============================================================
INSERT INTO telefone (id, ativo, created_at, updated_at, codigo_interno, ddd, numero, tipo, cliente_id) VALUES
(1, true, NOW(), NOW(), 'TEL001', '11', '99999-0001', 'CELULAR', 1),
(2, true, NOW(), NOW(), 'TEL002', '11', '98888-0002', 'CELULAR', 2),
(3, true, NOW(), NOW(), 'TEL003', '19', '97777-0003', 'CELULAR', 3);

-- ============================================================
-- DOCUMENTOS CLIENTE
-- ============================================================
INSERT INTO documento_cliente (id, ativo, created_at, updated_at, codigo_interno, tipo, numero, id_cliente) VALUES
(1, true, NOW(), NOW(), 'DOC001', 'RG', '12.345.678-9', 1),
(2, true, NOW(), NOW(), 'DOC002', 'RG', '98.765.432-1', 2),
(3, true, NOW(), NOW(), 'DOC003', 'CNH', '12345678901', 3);

-- ============================================================
-- PREFERENCIAS CLIENTE
-- ============================================================
INSERT INTO preferencia_cliente (id, ativo, created_at, updated_at, codigo_interno, chave, valor, cliente_id) VALUES
(1, true, NOW(), NOW(), 'PREF001', 'NOTIFICACAO_SMS', 'SIM', 1),
(2, true, NOW(), NOW(), 'PREF002', 'NOTIFICACAO_EMAIL', 'SIM', 1),
(3, true, NOW(), NOW(), 'PREF003', 'TIPO_CAFE', 'EXPRESSO', 2),
(4, true, NOW(), NOW(), 'PREF004', 'TIPO_LEITE', 'INTEGRAL', 2);

-- ============================================================
-- UNIDADES CAFETERIA
-- ============================================================
INSERT INTO unidade_cafeteria (id, ativo, created_at, updated_at, codigo_interno, nome, endereco, telefone, horario_funcionamento) VALUES
(1, true, NOW(), NOW(), 'UNI001', 'Bad Coffee - Centro', 'Rua das Flores, 100', '1133330001', 'Seg-Sab 07h-22h'),
(2, true, NOW(), NOW(), 'UNI002', 'Bad Coffee - Paulista', 'Av Paulista, 500', '1133330002', 'Seg-Dom 08h-23h');

-- ============================================================
-- FUNCIONARIOS
-- ============================================================
INSERT INTO funcionario (id, ativo, created_at, updated_at, codigo_interno, nome, cpf, cargo, salario, email, unidade_id) VALUES
(1, true, NOW(), NOW(), 'FUNC001', 'Carlos Souza', '222.333.444-55', 'BARISTA', 2200.00, 'carlos@badcoffee.com', 1),
(2, true, NOW(), NOW(), 'FUNC002', 'Ana Costa', '333.444.555-66', 'GERENTE', 5000.00, 'ana@badcoffee.com', 1),
(3, true, NOW(), NOW(), 'FUNC003', 'Lucas Pereira', '444.555.666-77', 'ATENDENTE', 1800.00, 'lucas@badcoffee.com', 2),
(4, true, NOW(), NOW(), 'FUNC004', 'Juliana Lima', '555.666.777-88', 'CAIXA', 2000.00, 'juliana@badcoffee.com', 2);

-- ============================================================
-- MESAS
-- ============================================================
INSERT INTO mesa (id, ativo, created_at, updated_at, codigo_interno, numero, capacidade, status, unidade_id) VALUES
(1, true, NOW(), NOW(), 'MESA001', 1, 2, 'LIVRE', 1),
(2, true, NOW(), NOW(), 'MESA002', 2, 4, 'LIVRE', 1),
(3, true, NOW(), NOW(), 'MESA003', 3, 6, 'LIVRE', 1),
(4, true, NOW(), NOW(), 'MESA004', 1, 2, 'LIVRE', 2),
(5, true, NOW(), NOW(), 'MESA005', 2, 4, 'OCUPADA', 2),
(6, true, NOW(), NOW(), 'MESA006', 3, 6, 'LIVRE', 2);

-- ============================================================
-- RESERVAS MESA
-- ============================================================
INSERT INTO reserva_mesa (id, ativo, created_at, updated_at, codigo_interno, data_reserva, hora_reserva, pessoas, cliente_id, mesa_id) VALUES
(1, true, NOW(), NOW(), 'RES001', '2024-12-01', '19:00', 4, 1, 2),
(2, true, NOW(), NOW(), 'RES002', '2024-12-02', '20:00', 2, 2, 5);

-- ============================================================
-- FILA ESPERA
-- ============================================================
INSERT INTO fila_espera (id, ativo, created_at, updated_at, codigo_interno, nome_cliente, quantidade_pessoas, posicao, status, unidade_id) VALUES
(1, true, NOW(), NOW(), 'FILA001', 'Fernando Alves', 3, 1, 'AGUARDANDO', 1),
(2, true, NOW(), NOW(), 'FILA002', 'Beatriz Rocha', 2, 2, 'AGUARDANDO', 1);

-- ============================================================
-- CUPONS
-- ============================================================
INSERT INTO cupom (id, ativo, created_at, updated_at, codigo_interno, codigo, descricao, tipo, valor, data_validade, usado) VALUES
(1, true, NOW(), NOW(), 'CUP001', 'BEMVINDO10', 'Cupom de boas vindas 10%', 'PORCENTAGEM', 10.0, '2025-12-31', false),
(2, true, NOW(), NOW(), 'CUP002', 'FREEGRATIS', 'Frete gratis', 'FRETE', 0.0, '2025-12-31', false),
(3, true, NOW(), NOW(), 'CUP003', 'Cafe50', 'R$5 de desconto', 'VALOR', 5.0, '2025-06-30', true);

-- ============================================================
-- PEDIDOS
-- ============================================================
INSERT INTO pedido (id, ativo, created_at, updated_at, codigo_interno, data_pedido, status, tipo, valor_total, taxa_servico, taxa_entrega, observacao, cliente_id, funcionario_id, unidade_id, mesa_id, cupom_id) VALUES
(1, true, NOW(), NOW(), 'PED001', NOW(), 'FINALIZADO', 'PRESENCIAL', 16.00, 1.60, 0.00, 'Cafe sem acucar', 1, 1, 1, 1, null),
(2, true, NOW(), NOW(), 'PED002', NOW(), 'EM_PREPARACAO', 'DELIVERY', 21.00, 0.00, 5.00, null, 2, 3, 2, null, 1),
(3, true, NOW(), NOW(), 'PED003', NOW(), 'PENDENTE', 'RETIRADA', 14.50, 0.00, 0.00, null, 3, null, 1, null, null);

-- ============================================================
-- ITENS PEDIDO
-- ============================================================
INSERT INTO item_pedido (id, ativo, created_at, updated_at, codigo_interno, quantidade, preco_unitario, subtotal, pedido_id, produto_id) VALUES
(1, true, NOW(), NOW(), 'ITEM001', 1, 6.00, 6.00, 1, 1),
(2, true, NOW(), NOW(), 'ITEM002', 1, 10.00, 10.00, 1, 2),
(3, true, NOW(), NOW(), 'ITEM003', 1, 10.00, 10.00, 2, 2),
(4, true, NOW(), NOW(), 'ITEM004', 1, 11.00, 11.00, 2, 6),
(5, true, NOW(), NOW(), 'ITEM005', 1, 7.00, 7.00, 3, 3),
(6, true, NOW(), NOW(), 'ITEM006', 1, 5.00, 5.00, 3, 5),
(7, true, NOW(), NOW(), 'ITEM007', 2, 6.00, 12.00, 1, 1),
(8, true, NOW(), NOW(), 'ITEM008', 1, 8.00, 8.00, 2, 4);

-- ============================================================
-- PAGAMENTOS
-- ============================================================
INSERT INTO pagamento (id, ativo, created_at, updated_at, codigo_interno, forma_pagamento, status, valor_total, valor_pago, troco, parcelas, numero_cartao_fake, cvv_fake, pedido_id) VALUES
(1, true, NOW(), NOW(), 'PAG001', 'CARTAO_CREDITO', 'APROVADO', 17.60, 17.60, 0.00, 1, '1234 **** 5678', '123', 1),
(2, true, NOW(), NOW(), 'PAG002', 'PIX', 'APROVADO', 26.00, 26.00, 0.00, 0, null, null, 2),
(3, true, NOW(), NOW(), 'PAG003', 'DINHEIRO', 'PENDENTE', 14.50, 14.50, 0.00, 0, null, null, 3);

-- ============================================================
-- PARCELAS PAGAMENTO
-- ============================================================
INSERT INTO parcela_pagamento (id, ativo, created_at, updated_at, codigo_interno, numero_parcela, valor, data_vencimento, data_pagamento, status, pagamento_id) VALUES
(1, true, NOW(), NOW(), 'PARC001', 1, 4.40, '2024-12-01', '2024-12-01', 'PAGO', 1),
(2, true, NOW(), NOW(), 'PARC002', 2, 4.40, '2025-01-01', null, 'PENDENTE', 1),
(3, true, NOW(), NOW(), 'PARC003', 3, 4.40, '2025-02-01', null, 'PENDENTE', 1),
(4, true, NOW(), NOW(), 'PARC004', 4, 4.40, '2025-03-01', null, 'PENDENTE', 1);

-- ============================================================
-- TRANSACOES PAGAMENTO
-- ============================================================
INSERT INTO transacao_pagamento (id, ativo, created_at, updated_at, codigo_interno, codigo_transacao, tipo, valor, status, pagamento_id) VALUES
(1, true, NOW(), NOW(), 'TRANS001', 'TXN-001', 'AUTORIZACAO', 17.60, 'APROVADO', 1),
(2, true, NOW(), NOW(), 'TRANS002', 'TXN-002', 'CAPTURA', 17.60, 'APROVADO', 1),
(3, true, NOW(), NOW(), 'TRANS003', 'TXN-003', 'PIX_ENVIADO', 26.00, 'APROVADO', 2);

-- ============================================================
-- DESCONTOS
-- ============================================================
INSERT INTO desconto (id, ativo, created_at, updated_at, codigo_interno, tipo, valor, descricao, pedido_id) VALUES
(1, true, NOW(), NOW(), 'DESC001', 'CUPOM', 2.60, 'Desconto cupom BEMVINDO10', 2);

-- ============================================================
-- TAXAS
-- ============================================================
INSERT INTO taxa (id, ativo, created_at, updated_at, codigo_interno, tipo, valor, descricao, pedido_id) VALUES
(1, true, NOW(), NOW(), 'TAXA001', 'SERVICO', 1.60, 'Taxa de servico 10%', 1),
(2, true, NOW(), NOW(), 'TAXA002', 'ENTREGA', 5.00, 'Taxa de entrega', 2);

-- ============================================================
-- ENTREGAS
-- ============================================================
INSERT INTO entrega (id, ativo, created_at, updated_at, codigo_interno, tipo, status, endereco_entrega, data_saida, data_previsao, data_entrega, pedido_id) VALUES
(1, true, NOW(), NOW(), 'ENT001', 'DELIVERY', 'EM_TRANSITO', 'Rua das Flores, 1000 - Apto 45 - Centro - SP', NOW(), DATEADD('DAY', 1, NOW()), null, 2);

-- ============================================================
-- RASTREIO ENTREGA
-- ============================================================
INSERT INTO rastreio_entrega (id, ativo, created_at, updated_at, codigo_interno, codigo_rastreio, status, localizacao, entrega_id) VALUES
(1, true, NOW(), NOW(), 'RAS001', 'BR123456789BR', 'EM_TRANSITO', 'Centro de Distribuicao - SP', 1);

-- ============================================================
-- NOTAS FISCAIS
-- ============================================================
INSERT INTO nota_fiscal (id, ativo, created_at, updated_at, codigo_interno, numero, chave_acesso, valor, data_emissao, pedido_id) VALUES
(1, true, NOW(), NOW(), 'NF001', 'NF-000001', '35240112345678901234567890123456789012345678', 17.60, NOW(), 1),
(2, true, NOW(), NOW(), 'NF002', 'NF-000002', '35240198765432109876543210987654321098765432', 21.00, NOW(), 2);

-- ============================================================
-- AVALIACOES PEDIDO
-- ============================================================
INSERT INTO avaliacao_pedido (id, ativo, created_at, updated_at, codigo_interno, nota, comentario, pedido_id) VALUES
(1, true, NOW(), NOW(), 'AVAL001', 5, 'Excelente cafe!', 1),
(2, true, NOW(), NOW(), 'AVAL002', 4, 'Muito bom, mas demorou', 2);

-- ============================================================
-- COMENTARIOS AVALIACAO
-- ============================================================
INSERT INTO comentario_avaliacao (id, ativo, created_at, updated_at, codigo_interno, texto, autor, avaliacao_id) VALUES
(1, true, NOW(), NOW(), 'COMENT001', 'Obrigado pelo feedback!', 'Gerencia', 1),
(2, true, NOW(), NOW(), 'COMENT002', 'Pedimos desculpas pelo atraso', 'Gerencia', 2);

-- ============================================================
-- NOTIFICACOES
-- ============================================================
INSERT INTO notificacao (id, ativo, created_at, updated_at, codigo_interno, tipo, mensagem, lida, cliente_id) VALUES
(1, true, NOW(), NOW(), 'NOTIF001', 'PEDIDO_CONFIRMADO', 'Seu pedido #PED001 foi confirmado!', false, 1),
(2, true, NOW(), NOW(), 'NOTIF002', 'PEDIDO_PRONTO', 'Seu pedido #PED002 esta pronto!', false, 2),
(3, true, NOW(), NOW(), 'NOTIF003', 'PROMOCAO', 'Ganhe 10% off no seu proximo pedido!', false, 3);

-- ============================================================
-- HISTORICO STATUS PEDIDO
-- ============================================================
INSERT INTO historico_status_pedido (id, ativo, created_at, updated_at, codigo_interno, status_anterior, status_novo, observacao, pedido_id) VALUES
(1, true, NOW(), NOW(), 'HIST001', 'PENDENTE', 'EM_PREPARACAO', 'Pedido iniciado', 1),
(2, true, NOW(), NOW(), 'HIST002', 'EM_PREPARACAO', 'PRONTO', 'Pedido pronto', 1),
(3, true, NOW(), NOW(), 'HIST003', 'PRONTO', 'FINALIZADO', 'Pedido finalizado', 1);

-- ============================================================
-- LOGS AUDITORIA
-- ============================================================
INSERT INTO log_auditoria (id, ativo, created_at, updated_at, codigo_interno, entidade, entidade_id, acao, valor_anterior, valor_novo, usuario) VALUES
(1, true, NOW(), NOW(), 'AUD001', 'Pedido', '1', 'CRIAR', null, '{"status":"PENDENTE"}', 'SISTEMA'),
(2, true, NOW(), NOW(), 'AUD002', 'Pedido', '1', 'ATUALIZAR', '{"status":"PENDENTE"}', '{"status":"EM_PREPARACAO"}', 'SISTEMA'),
(3, true, NOW(), NOW(), 'AUD003', 'Cliente', '1', 'ATUALIZAR', '{"nome":"Joao"}', '{"nome":"João Silva"}', 'SISTEMA');

-- ============================================================
-- EVENTOS SISTEMA
-- ============================================================
INSERT INTO evento_sistema (id, ativo, created_at, updated_at, codigo_interno, tipo, descricao, dados) VALUES
(1, true, NOW(), NOW(), 'EVT001', 'SISTEMA_INICIADO', 'Sistema inicializado com sucesso', '{"versao":"0.0.1"}'),
(2, true, NOW(), NOW(), 'EVT002', 'PAGAMENTO_PROCESSADO', 'Pagamento processado com sucesso', '{"pedidoId":1}'),
(3, true, NOW(), NOW(), 'EVT003', 'EMAIL_ENVIADO', 'Email enviado para cliente', '{"clienteId":1}');

-- ============================================================
-- CONFIGURACOES SISTEMA
-- ============================================================
INSERT INTO configuracao_sistema (id, ativo, created_at, updated_at, codigo_interno, chave, valor, descricao) VALUES
(1, true, NOW(), NOW(), 'CONF001', 'TAXA_SERVICO', '10.0', 'Taxa de servico padrao em percentual'),
(2, true, NOW(), NOW(), 'CONF002', 'TAXA_ENTREGA', '5.0', 'Taxa de entrega padrao em reais'),
(3, true, NOW(), NOW(), 'CONF003', 'PARCELAS_MAXIMO', '12', 'Numero maximo de parcelas'),
(4, true, NOW(), NOW(), 'CONF004', 'DESCONTO_MAXIMO', '50.0', 'Desconto maximo permitido em percentual');

-- ============================================================
-- TOKEN RESET SENHA
-- ============================================================
INSERT INTO token_reset_senha (id, ativo, created_at, updated_at, codigo_interno, token, expiracao, usado, cliente_id) VALUES
(1, true, NOW(), NOW(), 'TOKEN001', 'abc123tokendef456', DATEADD('DAY', 1, NOW()), false, 1),
(2, true, NOW(), NOW(), 'TOKEN002', 'xyz789tokenghi012', DATEADD('DAY', 1, NOW()), true, 2);

-- ============================================================
-- SESSAO USUARIO
-- ============================================================
INSERT INTO sessao_usuario (id, ativo, created_at, updated_at, codigo_interno, token, data_login, data_expiracao, ativa, cliente_id) VALUES
(1, true, NOW(), NOW(), 'SES001', 'sessao-token-fake-001', NOW(), DATEADD('DAY', 7, NOW()), true, 1),
(2, true, NOW(), NOW(), 'SES002', 'sessao-token-fake-002', NOW(), DATEADD('DAY', 7, NOW()), true, 2);

-- ============================================================
-- Reset identity counters (gambiarra para funcionar)
-- ============================================================
ALTER TABLE categoria_produto ALTER COLUMN id RESTART WITH 10;
ALTER TABLE subcategoria_produto ALTER COLUMN id RESTART WITH 10;
ALTER TABLE fornecedor ALTER COLUMN id RESTART WITH 10;
ALTER TABLE produto ALTER COLUMN id RESTART WITH 20;
ALTER TABLE ingrediente ALTER COLUMN id RESTART WITH 20;
ALTER TABLE alergeno ALTER COLUMN id RESTART WITH 10;
ALTER TABLE lote_produto ALTER COLUMN id RESTART WITH 10;
ALTER TABLE cliente ALTER COLUMN id RESTART WITH 10;
ALTER TABLE endereco ALTER COLUMN id RESTART WITH 10;
ALTER TABLE telefone ALTER COLUMN id RESTART WITH 10;
ALTER TABLE documento_cliente ALTER COLUMN id RESTART WITH 10;
ALTER TABLE preferencia_cliente ALTER COLUMN id RESTART WITH 10;
ALTER TABLE unidade_cafeteria ALTER COLUMN id RESTART WITH 10;
ALTER TABLE funcionario ALTER COLUMN id RESTART WITH 10;
ALTER TABLE mesa ALTER COLUMN id RESTART WITH 10;
ALTER TABLE reserva_mesa ALTER COLUMN id RESTART WITH 10;
ALTER TABLE fila_espera ALTER COLUMN id RESTART WITH 10;
ALTER TABLE cupom ALTER COLUMN id RESTART WITH 10;
ALTER TABLE pedido ALTER COLUMN id RESTART WITH 10;
ALTER TABLE item_pedido ALTER COLUMN id RESTART WITH 10;
ALTER TABLE pagamento ALTER COLUMN id RESTART WITH 10;
ALTER TABLE parcela_pagamento ALTER COLUMN id RESTART WITH 10;
ALTER TABLE transacao_pagamento ALTER COLUMN id RESTART WITH 10;
ALTER TABLE desconto ALTER COLUMN id RESTART WITH 10;
ALTER TABLE taxa ALTER COLUMN id RESTART WITH 10;
ALTER TABLE entrega ALTER COLUMN id RESTART WITH 10;
ALTER TABLE rastreio_entrega ALTER COLUMN id RESTART WITH 10;
ALTER TABLE nota_fiscal ALTER COLUMN id RESTART WITH 10;
ALTER TABLE avaliacao_pedido ALTER COLUMN id RESTART WITH 10;
ALTER TABLE comentario_avaliacao ALTER COLUMN id RESTART WITH 10;
ALTER TABLE notificacao ALTER COLUMN id RESTART WITH 10;
ALTER TABLE historico_status_pedido ALTER COLUMN id RESTART WITH 10;
ALTER TABLE log_auditoria ALTER COLUMN id RESTART WITH 10;
ALTER TABLE evento_sistema ALTER COLUMN id RESTART WITH 10;
ALTER TABLE configuracao_sistema ALTER COLUMN id RESTART WITH 10;
ALTER TABLE token_reset_senha ALTER COLUMN id RESTART WITH 10;
ALTER TABLE sessao_usuario ALTER COLUMN id RESTART WITH 10;
