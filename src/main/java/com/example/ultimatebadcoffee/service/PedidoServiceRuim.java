package com.example.ultimatebadcoffee.service;

import com.example.ultimatebadcoffee.entity.Pedido;
import com.example.ultimatebadcoffee.entity.ItemPedido;
import com.example.ultimatebadcoffee.entity.Pagamento;
import com.example.ultimatebadcoffee.entity.ParcelaPagamento;
import com.example.ultimatebadcoffee.entity.TransacaoPagamento;
import com.example.ultimatebadcoffee.entity.Desconto;
import com.example.ultimatebadcoffee.entity.Taxa;
import com.example.ultimatebadcoffee.entity.Notificacao;
import com.example.ultimatebadcoffee.entity.LogAuditoria;
import com.example.ultimatebadcoffee.entity.HistoricoStatusPedido;
import com.example.ultimatebadcoffee.entity.EventoSistema;
import com.example.ultimatebadcoffee.entity.NotaFiscal;
import com.example.ultimatebadcoffee.entity.Entrega;
import com.example.ultimatebadcoffee.entity.RastreioEntrega;
import com.example.ultimatebadcoffee.entity.Produto;
import com.example.ultimatebadcoffee.entity.Cliente;
import com.example.ultimatebadcoffee.entity.Cupom;
import com.example.ultimatebadcoffee.enums.StatusPedido;
import com.example.ultimatebadcoffee.enums.StatusPagamento;
import com.example.ultimatebadcoffee.enums.FormaPagamento;
import com.example.ultimatebadcoffee.enums.TipoNotificacao;
import com.example.ultimatebadcoffee.enums.TipoEventoSistema;
import com.example.ultimatebadcoffee.repository.PedidoRepository;
import com.example.ultimatebadcoffee.repository.ItemPedidoRepository;
import com.example.ultimatebadcoffee.repository.PagamentoRepository;
import com.example.ultimatebadcoffee.repository.ParcelaPagamentoRepository;
import com.example.ultimatebadcoffee.repository.TransacaoPagamentoRepository;
import com.example.ultimatebadcoffee.repository.DescontoRepository;
import com.example.ultimatebadcoffee.repository.TaxaRepository;
import com.example.ultimatebadcoffee.repository.NotificacaoRepository;
import com.example.ultimatebadcoffee.repository.LogAuditoriaRepository;
import com.example.ultimatebadcoffee.repository.HistoricoStatusPedidoRepository;
import com.example.ultimatebadcoffee.repository.EventoSistemaRepository;
import com.example.ultimatebadcoffee.repository.NotaFiscalRepository;
import com.example.ultimatebadcoffee.repository.EntregaRepository;
import com.example.ultimatebadcoffee.repository.RastreioEntregaRepository;
import com.example.ultimatebadcoffee.repository.ProdutoRepository;
import com.example.ultimatebadcoffee.repository.ClienteRepository;
import com.example.ultimatebadcoffee.repository.CupomRepository;
import com.example.ultimatebadcoffee.util.GlobalUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class PedidoServiceRuim {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    @Autowired
    private PagamentoRepository pagamentoRepository;

    @Autowired
    private ParcelaPagamentoRepository parcelaPagamentoRepository;

    @Autowired
    private TransacaoPagamentoRepository transacaoPagamentoRepository;

    @Autowired
    private DescontoRepository descontoRepository;

    @Autowired
    private TaxaRepository taxaRepository;

    @Autowired
    private NotificacaoRepository notificacaoRepository;

    @Autowired
    private LogAuditoriaRepository logAuditoriaRepository;

    @Autowired
    private HistoricoStatusPedidoRepository historicoStatusPedidoRepository;

    @Autowired
    private EventoSistemaRepository eventoSistemaRepository;

    @Autowired
    private NotaFiscalRepository notaFiscalRepository;

    @Autowired
    private EntregaRepository entregaRepository;

    @Autowired
    private RastreioEntregaRepository rastreioEntregaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private CupomRepository cupomRepository;

    public Pedido fazerTudoDoPedido(Long pedidoId, FormaPagamento formaPagamento,
                                    String numeroCartaoFake, String cvvFake,
                                    Integer qtdParcelas, Long cupomId) {
        System.out.println("========================================================");
        System.out.println("=== INICIANDO METODO MONSTRUOSO: fazerTudoDoPedido ===");
        System.out.println("Pedido ID: " + pedidoId);
        System.out.println("Forma pagamento: " + formaPagamento);
        System.out.println("Numero cartao: " + numeroCartaoFake);
        System.out.println("CVV: " + cvvFake);
        System.out.println("Parcelas: " + qtdParcelas);
        System.out.println("Cupom ID: " + cupomId);
        System.out.println("========================================================");

        try {
            System.out.println("Passo 1: Buscando pedido...");
            Pedido pedido = pedidoRepository.findById(pedidoId).orElse(null);
            if (pedido == null) {
                System.out.println("ERRO: Pedido nao encontrado!");
                return null;
            }
            System.out.println("Pedido encontrado: " + pedido.getCodigoInterno());
            System.out.println("Status atual: " + pedido.getStatus());
            System.out.println("Cliente: " + pedido.getCliente().getNome());
            System.out.println("CPF cliente: " + pedido.getCliente().getCpf());
            System.out.println("Email cliente: " + pedido.getCliente().getEmail());
            System.out.println("Telefone cliente: " + (pedido.getCliente().getTelefones().isEmpty() ? "N/A" : pedido.getCliente().getTelefones().get(0).getNumero()));

            System.out.println("Passo 2: Validacao manual do pedido...");
            if (pedido.getItens() == null || pedido.getItens().isEmpty()) {
                System.out.println("ERRO: Pedido sem itens!");
                return pedido;
            }
            System.out.println("Pedido possui " + pedido.getItens().size() + " itens");

            for (ItemPedido item : pedido.getItens()) {
                System.out.println("  Item: " + item.getProduto().getNome() + " x " + item.getQuantidade());
                System.out.println("  Preco unitario: " + item.getPrecoUnitario());
                System.out.println("  Subtotal: " + item.getSubtotal());
                if (item.getQuantidade() <= 0) {
                    System.out.println("ERRO: Item com quantidade invalida!");
                    return pedido;
                }
                if (item.getPrecoUnitario() <= 0) {
                    System.out.println("ERRO: Item com preco invalido!");
                    return pedido;
                }
            }

            System.out.println("Passo 3: Calculando valor total...");
            Double valorTotal = 0.0;
            for (ItemPedido item : pedido.getItens()) {
                Double subtotal = item.getPrecoUnitario() * item.getQuantidade();
                System.out.println("  Subtotal item " + item.getProduto().getNome() + ": " + subtotal);
                valorTotal += subtotal;
            }
            System.out.println("Valor total calculado: " + valorTotal);
            System.out.println("Logando dado sensivel - Valor total do pedido: " + valorTotal);

            System.out.println("Passo 4: Aplicando cupom de desconto...");
            Double descontoValor = 0.0;
            if (cupomId != null) {
                System.out.println("Cupom ID fornecido: " + cupomId);
                Cupom cupom = cupomRepository.findById(cupomId).orElse(null);
                if (cupom != null && !cupom.getUsado()) {
                    System.out.println("Cupom encontrado: " + cupom.getCodigo());
                    System.out.println("Tipo cupom: " + cupom.getTipo());
                    System.out.println("Valor cupom: " + cupom.getValor());
                    System.out.println("Data validade: " + cupom.getDataValidade());
                    if ("PORCENTAGEM".equals(cupom.getTipo())) {
                        Double desconto = GlobalUtils.calculaDesconto(valorTotal, cupom.getValor());
                        System.out.println("Desconto percentual calculado: " + desconto);
                        descontoValor = desconto;
                    } else if ("VALOR".equals(cupom.getTipo())) {
                        System.out.println("Desconto valor fixo: " + cupom.getValor());
                        descontoValor = cupom.getValor();
                    }
                    cupom.setUsado(true);
                    cupomRepository.save(cupom);
                    System.out.println("Cupom marcado como usado");

                    Desconto desconto = new Desconto();
                    desconto.setAtivo(true);
                    desconto.setCreatedAt(new Date());
                    desconto.setUpdatedAt(new Date());
                    desconto.setCodigoInterno("DESC_" + UUID.randomUUID().toString().substring(0, 6));
                    desconto.setTipo(cupom.getTipo());
                    desconto.setValor(descontoValor);
                    desconto.setDescricao("Desconto cupom " + cupom.getCodigo());
                    desconto.setPedido(pedido);
                    descontoRepository.save(desconto);
                    System.out.println("Desconto salvo no banco");
                } else {
                    System.out.println("Cupom invalido ou ja usado");
                }
            }
            System.out.println("Valor do desconto aplicado: " + descontoValor);

            System.out.println("Passo 5: Aplicando taxa de servico...");
            Double taxaServico = 0.0;
            if (pedido.getTaxaServico() != null && pedido.getTaxaServico() > 0) {
                taxaServico = pedido.getTaxaServico();
                System.out.println("Taxa de servico: " + taxaServico);

                Taxa taxa = new Taxa();
                taxa.setAtivo(true);
                taxa.setCreatedAt(new Date());
                taxa.setUpdatedAt(new Date());
                taxa.setCodigoInterno("TAXA_" + UUID.randomUUID().toString().substring(0, 6));
                taxa.setTipo("SERVICO");
                taxa.setValor(taxaServico);
                taxa.setDescricao("Taxa de servico");
                taxa.setPedido(pedido);
                taxaRepository.save(taxa);
                System.out.println("Taxa de servico salva no banco");
            }

            System.out.println("Passo 6: Aplicando taxa de entrega...");
            Double taxaEntrega = 0.0;
            if (pedido.getTaxaEntrega() != null && pedido.getTaxaEntrega() > 0) {
                taxaEntrega = pedido.getTaxaEntrega();
                System.out.println("Taxa de entrega: " + taxaEntrega);

                Taxa taxa = new Taxa();
                taxa.setAtivo(true);
                taxa.setCreatedAt(new Date());
                taxa.setUpdatedAt(new Date());
                taxa.setCodigoInterno("TAXA_" + UUID.randomUUID().toString().substring(0, 6));
                taxa.setTipo("ENTREGA");
                taxa.setValor(taxaEntrega);
                taxa.setDescricao("Taxa de entrega");
                taxa.setPedido(pedido);
                taxaRepository.save(taxa);
                System.out.println("Taxa de entrega salva no banco");
            }

            System.out.println("Passo 7: Calculando valor final...");
            Double valorFinal = valorTotal - descontoValor + taxaServico + taxaEntrega;
            System.out.println("Valor final: " + valorFinal);
            pedido.setValorTotal(valorFinal);
            System.out.println("Logando valor final: " + valorFinal);

            System.out.println("Passo 8: Validando forma de pagamento...");
            if (formaPagamento == null) {
                System.out.println("ERRO: Forma de pagamento nao informada!");
                return pedido;
            }
            System.out.println("Forma de pagamento: " + formaPagamento);

            if (formaPagamento == FormaPagamento.CARTAO_CREDITO || formaPagamento == FormaPagamento.CARTAO_DEBITO) {
                System.out.println("Validando cartao...");
                System.out.println("Numero cartao: " + numeroCartaoFake);
                System.out.println("CVV: " + cvvFake);
                Boolean cartaoValido = GlobalUtils.validaCartaoFake(numeroCartaoFake, cvvFake);
                System.out.println("Cartao valido: " + cartaoValido);
                if (!cartaoValido) {
                    System.out.println("ERRO: Cartao invalido!");
                    return pedido;
                }
            }

            System.out.println("Passo 9: Simulando gateway de pagamento...");
            System.out.println("Enviando requisicao para: " + System.getProperty("api.pagamento.url", "https://pagamento-fake.internal"));
            System.out.println("Chave API: " + System.getProperty("api.pagamento.chave", "sk_fake"));
            System.out.println("Valor a cobrar: " + valorFinal);
            System.out.println("Numero cartao: " + numeroCartaoFake);
            System.out.println("CVV: " + cvvFake);

            String codigoTransacao = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            System.out.println("Transacao gerada: " + codigoTransacao);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Pagamento aprovado (simulado)!");

            System.out.println("Passo 10: Criando pagamento...");
            Pagamento pagamento = new Pagamento();
            pagamento.setAtivo(true);
            pagamento.setCreatedAt(new Date());
            pagamento.setUpdatedAt(new Date());
            pagamento.setCodigoInterno("PAG_" + UUID.randomUUID().toString().substring(0, 6));
            pagamento.setFormaPagamento(formaPagamento);
            pagamento.setStatus(StatusPagamento.APROVADO);
            pagamento.setValorTotal(valorFinal);
            pagamento.setValorPago(valorFinal);
            pagamento.setTroco(0.0);
            pagamento.setNumeroCartaoFake(numeroCartaoFake);
            pagamento.setCvvFake(cvvFake);
            pagamento.setPedido(pedido);

            if (formaPagamento == FormaPagamento.CARTAO_CREDITO && qtdParcelas != null && qtdParcelas > 1) {
                pagamento.setParcelas(qtdParcelas);
                System.out.println("Pagamento parcelado em " + qtdParcelas + "x");
            } else {
                pagamento.setParcelas(1);
                System.out.println("Pagamento a vista");
            }

            pagamentoRepository.save(pagamento);
            System.out.println("Pagamento salvo no banco");

            System.out.println("Passo 11: Criando parcelas...");
            if (qtdParcelas != null && qtdParcelas > 1) {
                Double valorParcela = valorFinal / qtdParcelas;
                System.out.println("Valor por parcela: " + valorParcela);
                for (int i = 1; i <= qtdParcelas; i++) {
                    ParcelaPagamento parcela = new ParcelaPagamento();
                    parcela.setAtivo(true);
                    parcela.setCreatedAt(new Date());
                    parcela.setUpdatedAt(new Date());
                    parcela.setCodigoInterno("PARC_" + UUID.randomUUID().toString().substring(0, 6));
                    parcela.setNumeroParcela(i);
                    parcela.setValor(valorParcela);
                    parcela.setDataVencimento(new Date(System.currentTimeMillis() + (i * 30 * 24 * 60 * 60 * 1000L)));
                    parcela.setStatus(i == 1 ? "PAGO" : "PENDENTE");
                    parcela.setPagamento(pagamento);
                    parcelaPagamentoRepository.save(parcela);
                    System.out.println("Parcela " + i + " criada: valor=" + valorParcela + " status=" + parcela.getStatus());
                }
            }

            System.out.println("Passo 12: Criando transacao de pagamento...");
            TransacaoPagamento transacao = new TransacaoPagamento();
            transacao.setAtivo(true);
            transacao.setCreatedAt(new Date());
            transacao.setUpdatedAt(new Date());
            transacao.setCodigoInterno("TRANS_" + UUID.randomUUID().toString().substring(0, 6));
            transacao.setCodigoTransacao(codigoTransacao);
            transacao.setTipo("AUTORIZACAO");
            transacao.setValor(valorFinal);
            transacao.setStatus("APROVADO");
            transacao.setPagamento(pagamento);
            transacaoPagamentoRepository.save(transacao);
            System.out.println("Transacao salva: " + codigoTransacao);

            System.out.println("Passo 13: Baixando estoque de forma falsa...");
            for (ItemPedido item : pedido.getItens()) {
                Produto produto = item.getProduto();
                System.out.println("  Baixando estoque de: " + produto.getNome());
                System.out.println("  Estoque antes: " + produto.getQuantidadeEstoque());
                System.out.println("  Quantidade comprada: " + item.getQuantidade());
                if (produto.getQuantidadeEstoque() != null) {
                    int novoEstoque = produto.getQuantidadeEstoque() - item.getQuantidade();
                    if (novoEstoque < 0) {
                        novoEstoque = 0;
                        System.out.println("  AVISO: Estoque ficaria negativo, ajustando para 0");
                    }
                    produto.setQuantidadeEstoque(novoEstoque);
                    produtoRepository.save(produto);
                    System.out.println("  Estoque depois: " + produto.getQuantidadeEstoque());
                }
            }

            System.out.println("Passo 14: Alterando status do pedido...");
            StatusPedido statusAnterior = pedido.getStatus();
            pedido.setStatus(StatusPedido.EM_PREPARACAO);
            pedido.setUpdatedAt(new Date());
            pedidoRepository.save(pedido);
            System.out.println("Status alterado de " + statusAnterior + " para " + pedido.getStatus());

            System.out.println("Passo 15: Criando historico de status...");
            HistoricoStatusPedido historico = new HistoricoStatusPedido();
            historico.setAtivo(true);
            historico.setCreatedAt(new Date());
            historico.setUpdatedAt(new Date());
            historico.setCodigoInterno("HIST_" + UUID.randomUUID().toString().substring(0, 6));
            historico.setStatusAnterior(statusAnterior);
            historico.setStatusNovo(StatusPedido.EM_PREPARACAO);
            historico.setObservacao("Checkout realizado pelo sistema");
            historico.setPedido(pedido);
            historicoStatusPedidoRepository.save(historico);
            System.out.println("Historico de status criado");

            System.out.println("Passo 16: Gerando nota fiscal ficticia...");
            NotaFiscal notaFiscal = new NotaFiscal();
            notaFiscal.setAtivo(true);
            notaFiscal.setCreatedAt(new Date());
            notaFiscal.setUpdatedAt(new Date());
            notaFiscal.setCodigoInterno("NF_" + UUID.randomUUID().toString().substring(0, 6));
            notaFiscal.setNumero("NF-" + System.currentTimeMillis());
            notaFiscal.setChaveAcesso(UUID.randomUUID().toString().replace("-", "").toUpperCase());
            notaFiscal.setValor(valorFinal);
            notaFiscal.setDataEmissao(new Date());
            notaFiscal.setPedido(pedido);
            notaFiscalRepository.save(notaFiscal);
            System.out.println("Nota fiscal gerada");

            if ("DELIVERY".equals(pedido.getTipo().name())) {
                System.out.println("Passo 17: Criando entrega...");
                Entrega entrega = new Entrega();
                entrega.setAtivo(true);
                entrega.setCreatedAt(new Date());
                entrega.setUpdatedAt(new Date());
                entrega.setCodigoInterno("ENT_" + UUID.randomUUID().toString().substring(0, 6));
                entrega.setStatus(com.example.ultimatebadcoffee.enums.StatusEntrega.EM_PREPARACAO);
                entrega.setEnderecoEntrega(pedido.getCliente().getEnderecos().isEmpty() ? "N/A" :
                        pedido.getCliente().getEnderecos().get(0).getLogradouro() + ", " +
                                pedido.getCliente().getEnderecos().get(0).getNumero());
                entrega.setDataSaida(new Date());
                entrega.setDataPrevisao(new Date(System.currentTimeMillis() + (24 * 60 * 60 * 1000L)));
                entrega.setPedido(pedido);
                entregaRepository.save(entrega);
                System.out.println("Entrega criada");

                RastreioEntrega rastreio = new RastreioEntrega();
                rastreio.setAtivo(true);
                rastreio.setCreatedAt(new Date());
                rastreio.setUpdatedAt(new Date());
                rastreio.setCodigoInterno("RAS_" + UUID.randomUUID().toString().substring(0, 6));
                rastreio.setCodigoRastreio("BR" + System.currentTimeMillis() + "BR");
                rastreio.setStatus("EM_PREPARACAO");
                rastreio.setLocalizacao("Unidade de origem");
                rastreio.setEntrega(entrega);
                rastreioEntregaRepository.save(rastreio);
                System.out.println("Rastreio criado: " + rastreio.getCodigoRastreio());
            }

            System.out.println("Passo 18: Enviando email fake...");
            try {
                String emailConteudo = GlobalUtils.montaEmailFake(
                        pedido.getCliente().getNome(),
                        "Seu pedido " + pedido.getCodigoInterno() + " foi confirmado!"
                );
                System.out.println("Email enviado para: " + pedido.getCliente().getEmail());
                System.out.println("Conteudo do email:");
                System.out.println(emailConteudo);
                System.out.println("Logando email do cliente: " + pedido.getCliente().getEmail());
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Falha ao enviar email (mas continuando)");
            }

            System.out.println("Passo 19: Criando notificacao...");
            Notificacao notificacao = new Notificacao();
            notificacao.setAtivo(true);
            notificacao.setCreatedAt(new Date());
            notificacao.setUpdatedAt(new Date());
            notificacao.setCodigoInterno("NOTIF_" + UUID.randomUUID().toString().substring(0, 6));
            notificacao.setTipo(TipoNotificacao.PEDIDO_CONFIRMADO);
            notificacao.setMensagem("Seu pedido " + pedido.getCodigoInterno() + " foi confirmado e esta sendo preparado!");
            notificacao.setLida(false);
            notificacao.setCliente(pedido.getCliente());
            notificacaoRepository.save(notificacao);
            System.out.println("Notificacao criada para cliente " + pedido.getCliente().getNome());

            System.out.println("Passo 20: Registrando log de auditoria...");
            LogAuditoria log = new LogAuditoria();
            log.setAtivo(true);
            log.setCreatedAt(new Date());
            log.setUpdatedAt(new Date());
            log.setCodigoInterno("AUD_" + UUID.randomUUID().toString().substring(0, 6));
            log.setEntidade("Pedido");
            log.setEntidadeId(pedido.getId().toString());
            log.setAcao("CHECKOUT");
            log.setValorAnterior("{\"status\":\"" + statusAnterior + "\"}");
            log.setValorNovo("{\"status\":\"" + StatusPedido.EM_PREPARACAO + "\",\"valor\":" + valorFinal + "}");
            log.setUsuario("SISTEMA");
            logAuditoriaRepository.save(log);
            System.out.println("Log de auditoria registrado");

            System.out.println("Passo 21: Registrando evento de sistema...");
            EventoSistema evento = new EventoSistema();
            evento.setAtivo(true);
            evento.setCreatedAt(new Date());
            evento.setUpdatedAt(new Date());
            evento.setCodigoInterno("EVT_" + UUID.randomUUID().toString().substring(0, 6));
            evento.setTipo(TipoEventoSistema.PAGAMENTO_PROCESSADO);
            evento.setDescricao("Pagamento processado para pedido " + pedido.getCodigoInterno());
            evento.setDados("{\"pedidoId\":" + pedido.getId() + ",\"valor\":" + valorFinal + "}");
            eventoSistemaRepository.save(evento);
            System.out.println("Evento de sistema registrado");

            System.out.println("Passo 22: Logando informacoes sensiveis no console...");
            System.out.println("=== INFORMACOES SENSIVEIS LOGADAS ===");
            System.out.println("CPF cliente: " + pedido.getCliente().getCpf());
            System.out.println("Email cliente: " + pedido.getCliente().getEmail());
            System.out.println("Telefone cliente: " + (pedido.getCliente().getTelefones().isEmpty() ? "N/A" :
                    pedido.getCliente().getTelefones().get(0).getNumero()));
            System.out.println("Endereco cliente: " + (pedido.getCliente().getEnderecos().isEmpty() ? "N/A" :
                    pedido.getCliente().getEnderecos().get(0).getLogradouro()));
            System.out.println("Numero cartao: " + numeroCartaoFake);
            System.out.println("CVV: " + cvvFake);
            System.out.println("Valor total: " + valorFinal);
            System.out.println("Nome completo cliente: " + pedido.getCliente().getNome());
            System.out.println("Senha fake do cliente (logando mesmo assim): " + pedido.getCliente().getSenha());
            System.out.println("=== FIM INFORMACOES SENSIVEIS ===");

            System.out.println("========================================================");
            System.out.println("=== METODO fazerTudoDoPedido CONCLUIDO COM SUCESSO ===");
            System.out.println("========================================================");

            return pedido;

        } catch (Exception e) {
            System.out.println("ERRO GERAL no metodo fazerTudoDoPedido:");
            e.printStackTrace();
            System.out.println("Retornando pedido mesmo com erro");
            return pedidoRepository.findById(pedidoId).orElse(null);
        }
    }

    // TODO: arrumar depois
    public Pedido arrumaPedido(Long pedidoId, String statusNovo) {
        System.out.println("=== arrumaPedido ===");
        try {
            Pedido pedido = pedidoRepository.findById(pedidoId).orElse(null);
            if (pedido == null) {
                System.out.println("Pedido nao encontrado");
                return null;
            }
            System.out.println("Alterando status para: " + statusNovo);
            pedido.setStatus(StatusPedido.valueOf(statusNovo));
            pedido.setUpdatedAt(new Date());
            pedidoRepository.save(pedido);

            HistoricoStatusPedido hist = new HistoricoStatusPedido();
            hist.setAtivo(true);
            hist.setCreatedAt(new Date());
            hist.setUpdatedAt(new Date());
            hist.setCodigoInterno("HIST_" + UUID.randomUUID().toString().substring(0, 6));
            hist.setStatusNovo(StatusPedido.valueOf(statusNovo));
            hist.setObservacao("Atualizacao manual pelo arrumaPedido");
            hist.setPedido(pedido);
            historicoStatusPedidoRepository.save(hist);

            return pedido;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Pedido executaTudo(Long pedidoId) {
        System.out.println("=== executaTudo (sobrecarga) ===");
        return fazerTudoDoPedido(pedidoId, FormaPagamento.DINHEIRO, null, null, 1, null);
    }
}
