package com.example.ultimatebadcoffee.controller;

import com.example.ultimatebadcoffee.dto.ClienteDTO;
import com.example.ultimatebadcoffee.dto.ClienteRequest;
import com.example.ultimatebadcoffee.dto.ClienteResponse;
import com.example.ultimatebadcoffee.dto.ProdutoDTO;
import com.example.ultimatebadcoffee.dto.PedidoDTO;
import com.example.ultimatebadcoffee.dto.PagamentoDTO;
import com.example.ultimatebadcoffee.entity.Cliente;
import com.example.ultimatebadcoffee.entity.Endereco;
import com.example.ultimatebadcoffee.entity.Telefone;
import com.example.ultimatebadcoffee.entity.Produto;
import com.example.ultimatebadcoffee.entity.CategoriaProduto;
import com.example.ultimatebadcoffee.entity.SubcategoriaProduto;
import com.example.ultimatebadcoffee.entity.Ingrediente;
import com.example.ultimatebadcoffee.entity.Fornecedor;
import com.example.ultimatebadcoffee.entity.Estoque;
import com.example.ultimatebadcoffee.entity.Pedido;
import com.example.ultimatebadcoffee.entity.ItemPedido;
import com.example.ultimatebadcoffee.entity.Pagamento;
import com.example.ultimatebadcoffee.entity.Funcionario;
import com.example.ultimatebadcoffee.entity.UnidadeCafeteria;
import com.example.ultimatebadcoffee.entity.Mesa;
import com.example.ultimatebadcoffee.entity.ReservaMesa;
import com.example.ultimatebadcoffee.entity.Cupom;
import com.example.ultimatebadcoffee.entity.AvaliacaoPedido;
import com.example.ultimatebadcoffee.entity.Notificacao;
import com.example.ultimatebadcoffee.entity.LogAuditoria;
import com.example.ultimatebadcoffee.entity.EventoSistema;
import com.example.ultimatebadcoffee.enums.FormaPagamento;
import com.example.ultimatebadcoffee.enums.StatusPedido;
import com.example.ultimatebadcoffee.enums.TipoPedido;
import com.example.ultimatebadcoffee.repository.ClienteRepository;
import com.example.ultimatebadcoffee.repository.EnderecoRepository;
import com.example.ultimatebadcoffee.repository.TelefoneRepository;
import com.example.ultimatebadcoffee.repository.ProdutoRepository;
import com.example.ultimatebadcoffee.repository.CategoriaProdutoRepository;
import com.example.ultimatebadcoffee.repository.SubcategoriaProdutoRepository;
import com.example.ultimatebadcoffee.repository.IngredienteRepository;
import com.example.ultimatebadcoffee.repository.FornecedorRepository;
import com.example.ultimatebadcoffee.repository.EstoqueRepository;
import com.example.ultimatebadcoffee.repository.PedidoRepository;
import com.example.ultimatebadcoffee.repository.ItemPedidoRepository;
import com.example.ultimatebadcoffee.repository.PagamentoRepository;
import com.example.ultimatebadcoffee.repository.FuncionarioRepository;
import com.example.ultimatebadcoffee.repository.UnidadeCafeteriaRepository;
import com.example.ultimatebadcoffee.repository.MesaRepository;
import com.example.ultimatebadcoffee.repository.ReservaMesaRepository;
import com.example.ultimatebadcoffee.repository.CupomRepository;
import com.example.ultimatebadcoffee.repository.AvaliacaoPedidoRepository;
import com.example.ultimatebadcoffee.repository.NotificacaoRepository;
import com.example.ultimatebadcoffee.repository.LogAuditoriaRepository;
import com.example.ultimatebadcoffee.repository.EventoSistemaRepository;
import com.example.ultimatebadcoffee.service.PedidoServiceRuim;
import com.example.ultimatebadcoffee.util.GlobalUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class MonstroController extends BaseControllerRuim {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private TelefoneRepository telefoneRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaProdutoRepository categoriaProdutoRepository;

    @Autowired
    private SubcategoriaProdutoRepository subcategoriaProdutoRepository;

    @Autowired
    private IngredienteRepository ingredienteRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Autowired
    private EstoqueRepository estoqueRepository;

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    @Autowired
    private PagamentoRepository pagamentoRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private UnidadeCafeteriaRepository unidadeCafeteriaRepository;

    @Autowired
    private MesaRepository mesaRepository;

    @Autowired
    private ReservaMesaRepository reservaMesaRepository;

    @Autowired
    private CupomRepository cupomRepository;

    @Autowired
    private AvaliacaoPedidoRepository avaliacaoPedidoRepository;

    @Autowired
    private NotificacaoRepository notificacaoRepository;

    @Autowired
    private LogAuditoriaRepository logAuditoriaRepository;

    @Autowired
    private EventoSistemaRepository eventoSistemaRepository;

    @Autowired
    private PedidoServiceRuim pedidoServiceRuim;

    private static Integer contadorEstatico = 0;

    private final ConcurrentHashMap<Long, String> cacheRuim = new ConcurrentHashMap<>();

    public MonstroController() {
        System.out.println("=== MonstroController instanciado ===");
    }

    // ============================================================
    // CLIENTES
    // ============================================================

    @GetMapping("/clientes")
    public ResponseEntity<List<Cliente>> getClientes() {
        System.out.println("=== GET /api/clientes ===");
        try {
            List<Cliente> clientes = clienteRepository.findAll();
            System.out.println("Retornando " + clientes.size() + " clientes");
            return ResponseEntity.ok(clientes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<Cliente> getCliente(@PathVariable Long id) {
        System.out.println("=== GET /api/clientes/" + id + " ===");
        try {
            Cliente cliente = clienteRepository.findById(id).orElse(null);
            if (cliente == null) {
                System.out.println("Cliente nao encontrado, retornando 200 mesmo assim");
                return ResponseEntity.ok(new Cliente());
            }
            System.out.println("Cliente encontrado: " + cliente.getNome());
            System.out.println("CPF do cliente: " + cliente.getCpf());
            System.out.println("Email do cliente: " + cliente.getEmail());
            return ResponseEntity.ok(cliente);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new Cliente());
        }
    }

    @PostMapping("/clientes")
    public ResponseEntity<Cliente> postCliente(@RequestBody ClienteRequest request) {
        System.out.println("=== POST /api/clientes ===");
        try {
            Cliente cliente = new Cliente();
            cliente.setAtivo(true);
            cliente.setCreatedAt(new Date());
            cliente.setUpdatedAt(new Date());
            cliente.setCodigoInterno("CLI_" + System.currentTimeMillis());
            cliente.setNome(request.getNome());
            cliente.setEmail(request.getEmail());
            cliente.setCpf(request.getCpf());
            cliente.setSenha(request.getSenha());
            clienteRepository.save(cliente);
            System.out.println("Cliente criado: " + cliente.getNome());
            System.out.println("Senha do cliente (logando por segurança nenhuma): " + cliente.getSenha());
            return ResponseEntity.ok(cliente);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new Cliente());
        }
    }

    @PutMapping("/clientes/{id}")
    public ResponseEntity<Cliente> putCliente(@PathVariable Long id, @RequestBody ClienteDTO dto) {
        System.out.println("=== PUT /api/clientes/" + id + " ===");
        try {
            Cliente cliente = clienteRepository.findById(id).orElse(null);
            if (cliente == null) {
                System.out.println("Cliente nao encontrado");
                return ResponseEntity.ok(new Cliente());
            }
            if (dto.getId() != null) {
                System.out.println("ATENCAO: Atualizando ID do cliente (inseguro!)");
                cliente.setId(dto.getId());
            }
            if (dto.getNome() != null) cliente.setNome(dto.getNome());
            if (dto.getEmail() != null) cliente.setEmail(dto.getEmail());
            if (dto.getCpf() != null) {
                System.out.println("ATENCAO: Atualizando CPF: " + dto.getCpf());
                cliente.setCpf(dto.getCpf());
            }
            if (dto.getSenha() != null) {
                System.out.println("ATENCAO: Atualizando senha: " + dto.getSenha());
                cliente.setSenha(dto.getSenha());
            }
            cliente.setUpdatedAt(new Date());
            clienteRepository.save(cliente);
            System.out.println("Cliente atualizado: " + cliente.getNome());
            return ResponseEntity.ok(cliente);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new Cliente());
        }
    }

    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<Map<String, String>> deleteCliente(@PathVariable Long id) {
        System.out.println("=== DELETE /api/clientes/" + id + " ===");
        try {
            clienteRepository.deleteById(id);
            System.out.println("Cliente " + id + " deletado (ou tentativa)");
            Map<String, String> resposta = new HashMap<>();
            resposta.put("mensagem", "Cliente removido com sucesso");
            return ResponseEntity.ok(resposta);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> resposta = new HashMap<>();
            resposta.put("mensagem", "Erro ao remover cliente");
            return ResponseEntity.ok(resposta);
        }
    }

    // ============================================================
    // PRODUTOS
    // ============================================================

    @GetMapping("/produtos")
    public ResponseEntity<List<Produto>> getProdutos() {
        System.out.println("=== GET /api/produtos ===");
        try {
            return ResponseEntity.ok(produtoRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @GetMapping("/produtos/{id}")
    public ResponseEntity<Produto> getProduto(@PathVariable Long id) {
        System.out.println("=== GET /api/produtos/" + id + " ===");
        try {
            Produto p = produtoRepository.findById(id).orElse(null);
            if (p == null) {
                System.out.println("Produto nao encontrado");
                return ResponseEntity.ok(new Produto());
            }
            System.out.println("Produto encontrado: " + p.getNome() + " - Preco: " + p.getPreco());
            System.out.println("Ingredientes: " + (p.getIngredientes() != null ? p.getIngredientes().size() : 0));
            System.out.println("Lotes: " + (p.getLotes() != null ? p.getLotes().size() : 0));
            return ResponseEntity.ok(p);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new Produto());
        }
    }

    @PostMapping("/produtos")
    public ResponseEntity<Object> postProduto(@RequestBody ProdutoDTO dto) {
        System.out.println("=== POST /api/produtos ===");
        try {
            Produto p = new Produto();
            p.setAtivo(true);
            p.setCreatedAt(new Date());
            p.setUpdatedAt(new Date());
            p.setCodigoInterno("PROD_" + System.currentTimeMillis());
            p.setNome(dto.getNome());
            p.setDescricao(dto.getDescricao());
            p.setPreco(dto.getPreco());
            p.setQuantidadeEstoque(dto.getQuantidadeEstoque());
            if (dto.getCategoriaId() != null) {
                p.setCategoria(categoriaProdutoRepository.findById(dto.getCategoriaId()).orElse(null));
            }
            if (dto.getFornecedorId() != null) {
                p.setFornecedor(fornecedorRepository.findById(dto.getFornecedorId()).orElse(null));
            }
            produtoRepository.save(p);
            System.out.println("Produto criado: " + p.getNome());
            return fazCoisa(p, "Produto criado com sucesso");
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro ao criar produto");
        }
    }

    @PutMapping("/produtos/{id}")
    public ResponseEntity<Object> putProduto(@PathVariable Long id, @RequestBody Produto entity) {
        System.out.println("=== PUT /api/produtos/" + id + " ===");
        try {
            Produto p = produtoRepository.findById(id).orElse(null);
            if (p == null) {
                return erroGenerico("Produto nao encontrado");
            }
            if (entity.getId() != null) {
                System.out.println("ATENCAO: Atualizando ID do produto");
                p.setId(entity.getId());
            }
            if (entity.getNome() != null) p.setNome(entity.getNome());
            if (entity.getDescricao() != null) p.setDescricao(entity.getDescricao());
            if (entity.getPreco() != null) p.setPreco(entity.getPreco());
            if (entity.getQuantidadeEstoque() != null) p.setQuantidadeEstoque(entity.getQuantidadeEstoque());
            p.setUpdatedAt(new Date());
            produtoRepository.save(p);
            return fazCoisa(p);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro ao atualizar produto");
        }
    }

    @DeleteMapping("/produtos/{id}")
    public ResponseEntity<Map<String, String>> deleteProduto(@PathVariable Long id) {
        System.out.println("=== DELETE /api/produtos/" + id + " ===");
        try {
            produtoRepository.deleteById(id);
            Map<String, String> r = new HashMap<>();
            r.put("mensagem", "Produto removido");
            return ResponseEntity.ok(r);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> r = new HashMap<>();
            r.put("mensagem", "Erro ao remover produto");
            return ResponseEntity.ok(r);
        }
    }

    // ============================================================
    // CATEGORIAS
    // ============================================================

    @GetMapping("/categorias")
    public ResponseEntity<List<CategoriaProduto>> getCategorias() {
        System.out.println("=== GET /api/categorias ===");
        try {
            return ResponseEntity.ok(categoriaProdutoRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/categorias")
    public ResponseEntity<Object> postCategoria(@RequestBody CategoriaProduto entity) {
        System.out.println("=== POST /api/categorias ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("CAT_" + System.currentTimeMillis());
            categoriaProdutoRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // SUBCATEGORIAS
    // ============================================================

    @GetMapping("/subcategorias")
    public ResponseEntity<List<SubcategoriaProduto>> getSubcategorias() {
        System.out.println("=== GET /api/subcategorias ===");
        try {
            return ResponseEntity.ok(subcategoriaProdutoRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/subcategorias")
    public ResponseEntity<Object> postSubcategoria(@RequestBody SubcategoriaProduto entity) {
        System.out.println("=== POST /api/subcategorias ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("SUB_" + System.currentTimeMillis());
            subcategoriaProdutoRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // INGREDIENTES
    // ============================================================

    @GetMapping("/ingredientes")
    public ResponseEntity<List<Ingrediente>> getIngredientes() {
        System.out.println("=== GET /api/ingredientes ===");
        try {
            return ResponseEntity.ok(ingredienteRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/ingredientes")
    public ResponseEntity<Object> postIngrediente(@RequestBody Ingrediente entity) {
        System.out.println("=== POST /api/ingredientes ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("ING_" + System.currentTimeMillis());
            ingredienteRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // FORNECEDORES
    // ============================================================

    @GetMapping("/fornecedores")
    public ResponseEntity<List<Fornecedor>> getFornecedores() {
        System.out.println("=== GET /api/fornecedores ===");
        try {
            return ResponseEntity.ok(fornecedorRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/fornecedores")
    public ResponseEntity<Object> postFornecedor(@RequestBody Fornecedor entity) {
        System.out.println("=== POST /api/fornecedores ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("FOR_" + System.currentTimeMillis());
            fornecedorRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // ESTOQUES
    // ============================================================

    @GetMapping("/estoques")
    public ResponseEntity<List<Estoque>> getEstoques() {
        System.out.println("=== GET /api/estoques ===");
        try {
            return ResponseEntity.ok(estoqueRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/estoques")
    public ResponseEntity<Object> postEstoque(@RequestBody Estoque entity) {
        System.out.println("=== POST /api/estoques ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("EST_" + System.currentTimeMillis());
            estoqueRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    @PutMapping("/estoques/{id}")
    public ResponseEntity<Object> putEstoque(@PathVariable Long id, @RequestBody Estoque entity) {
        System.out.println("=== PUT /api/estoques/" + id + " ===");
        try {
            Estoque e = estoqueRepository.findById(id).orElse(null);
            if (e == null) return erroGenerico("Nao encontrado");
            if (entity.getQuantidadeAtual() != null) e.setQuantidadeAtual(entity.getQuantidadeAtual());
            if (entity.getQuantidadeMinima() != null) e.setQuantidadeMinima(entity.getQuantidadeMinima());
            e.setUpdatedAt(new Date());
            estoqueRepository.save(e);
            return fazCoisa(e);
        } catch (Exception ex) {
            ex.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // PEDIDOS
    // ============================================================

    @GetMapping("/pedidos")
    public ResponseEntity<List<Pedido>> getPedidos() {
        System.out.println("=== GET /api/pedidos ===");
        try {
            return ResponseEntity.ok(pedidoRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @GetMapping("/pedidos/{id}")
    public ResponseEntity<Pedido> getPedido(@PathVariable Long id) {
        System.out.println("=== GET /api/pedidos/" + id + " ===");
        try {
            Pedido p = pedidoRepository.findById(id).orElse(null);
            if (p == null) {
                System.out.println("Pedido nao encontrado, retornando 200");
                return ResponseEntity.ok(new Pedido());
            }
            System.out.println("Pedido: " + p.getCodigoInterno() + " - Status: " + p.getStatus());
            System.out.println("Valor total: " + p.getValorTotal());
            System.out.println("Itens: " + (p.getItens() != null ? p.getItens().size() : 0));
            return ResponseEntity.ok(p);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new Pedido());
        }
    }

    @PostMapping("/pedidos")
    public ResponseEntity<Object> postPedido(@RequestBody PedidoDTO dto) {
        System.out.println("=== POST /api/pedidos ===");
        try {
            Pedido pedido = new Pedido();
            pedido.setAtivo(true);
            pedido.setCreatedAt(new Date());
            pedido.setUpdatedAt(new Date());
            pedido.setCodigoInterno("PED_" + System.currentTimeMillis());
            pedido.setDataPedido(new Date());
            pedido.setStatus(StatusPedido.PENDENTE);
            pedido.setTipo(TipoPedido.valueOf(dto.getTipo()));
            pedido.setObservacao(dto.getObservacao());

            if (dto.getClienteId() != null) {
                pedido.setCliente(clienteRepository.findById(dto.getClienteId()).orElse(null));
            }
            if (dto.getFuncionarioId() != null) {
                pedido.setFuncionarioResponsavel(funcionarioRepository.findById(dto.getFuncionarioId()).orElse(null));
            }
            if (dto.getUnidadeId() != null) {
                pedido.setUnidadeCafeteria(unidadeCafeteriaRepository.findById(dto.getUnidadeId()).orElse(null));
            }
            if (dto.getMesaId() != null) {
                pedido.setMesa(mesaRepository.findById(dto.getMesaId()).orElse(null));
            }
            if (dto.getCupomId() != null) {
                pedido.setCupom(cupomRepository.findById(dto.getCupomId()).orElse(null));
            }

            pedidoRepository.save(pedido);

            if (dto.getProdutosIds() != null && dto.getQuantidades() != null) {
                for (int i = 0; i < dto.getProdutosIds().size(); i++) {
                    Long prodId = dto.getProdutosIds().get(i);
                    Integer qtd = i < dto.getQuantidades().size() ? dto.getQuantidades().get(i) : 1;
                    Produto prod = produtoRepository.findById(prodId).orElse(null);
                    if (prod != null) {
                        ItemPedido item = new ItemPedido();
                        item.setAtivo(true);
                        item.setCreatedAt(new Date());
                        item.setUpdatedAt(new Date());
                        item.setCodigoInterno("ITEM_" + UUID.randomUUID().toString().substring(0, 6));
                        item.setQuantidade(qtd);
                        item.setPrecoUnitario(prod.getPreco());
                        item.setSubtotal(prod.getPreco() * qtd);
                        item.setPedido(pedido);
                        item.setProduto(prod);
                        itemPedidoRepository.save(item);
                        System.out.println("Item adicionado: " + prod.getNome() + " x" + qtd);
                    }
                }
            }

            System.out.println("Pedido criado: " + pedido.getCodigoInterno());
            return fazCoisa(pedido, "Pedido criado com sucesso");
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro ao criar pedido");
        }
    }

    @PutMapping("/pedidos/{id}")
    public ResponseEntity<Object> putPedido(@PathVariable Long id, @RequestBody Pedido entity) {
        System.out.println("=== PUT /api/pedidos/" + id + " ===");
        System.out.println("ATENCAO: Endpoint PUT inseguro - permitindo atualizar campos criticos");
        try {
            Pedido p = pedidoRepository.findById(id).orElse(null);
            if (p == null) return erroGenerico("Nao encontrado");

            if (entity.getId() != null) {
                System.out.println("Atualizando ID: " + entity.getId());
                p.setId(entity.getId());
            }
            if (entity.getCliente() != null) {
                System.out.println("Atualizando cliente: " + entity.getCliente().getNome());
                p.setCliente(entity.getCliente());
            }
            if (entity.getValorTotal() != null) {
                System.out.println("Atualizando valor total: " + entity.getValorTotal());
                p.setValorTotal(entity.getValorTotal());
            }
            if (entity.getStatus() != null) {
                System.out.println("Atualizando status: " + entity.getStatus());
                p.setStatus(entity.getStatus());
            }
            if (entity.getPagamento() != null) {
                System.out.println("Atualizando pagamento");
                p.setPagamento(entity.getPagamento());
            }
            if (entity.getFuncionarioResponsavel() != null) {
                System.out.println("Atualizando funcionario responsavel");
                p.setFuncionarioResponsavel(entity.getFuncionarioResponsavel());
            }
            if (entity.getUnidadeCafeteria() != null) {
                System.out.println("Atualizando unidade cafeteria");
                p.setUnidadeCafeteria(entity.getUnidadeCafeteria());
            }
            if (entity.getDataPedido() != null) {
                System.out.println("Atualizando data criacao: " + entity.getDataPedido());
                p.setDataPedido(entity.getDataPedido());
            }
            p.setUpdatedAt(new Date());
            pedidoRepository.save(p);
            return fazCoisa(p);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro ao atualizar pedido");
        }
    }

    @DeleteMapping("/pedidos/{id}")
    public ResponseEntity<Map<String, String>> deletePedido(@PathVariable Long id) {
        System.out.println("=== DELETE /api/pedidos/" + id + " ===");
        try {
            pedidoRepository.deleteById(id);
            Map<String, String> r = new HashMap<>();
            r.put("mensagem", "Pedido removido");
            return ResponseEntity.ok(r);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> r = new HashMap<>();
            r.put("mensagem", "Erro");
            return ResponseEntity.ok(r);
        }
    }

    @PostMapping("/pedidos/{id}/checkout")
    public ResponseEntity<Object> checkoutPedido(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        System.out.println("=== POST /api/pedidos/" + id + "/checkout ===");
        try {
            String formaPgto = (String) body.getOrDefault("formaPagamento", "DINHEIRO");
            String numeroCartao = (String) body.getOrDefault("numeroCartao", null);
            String cvv = (String) body.getOrDefault("cvv", null);
            Integer parcelas = (Integer) body.getOrDefault("parcelas", 1);
            Long cupomId = body.get("cupomId") != null ? Long.valueOf(body.get("cupomId").toString()) : null;

            System.out.println("Forma pagamento: " + formaPgto);
            System.out.println("Numero cartao: " + numeroCartao);
            System.out.println("CVV: " + cvv);
            System.out.println("Parcelas: " + parcelas);
            System.out.println("Cupom: " + cupomId);

            FormaPagamento forma = FormaPagamento.valueOf(formaPgto);
            Pedido resultado = pedidoServiceRuim.fazerTudoDoPedido(id, forma, numeroCartao, cvv, parcelas, cupomId);
            if (resultado == null) {
                return erroGenerico("Erro no checkout");
            }
            return fazCoisa(resultado, "Checkout realizado com sucesso (ou nao)");
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro no checkout: " + e.getMessage());
        }
    }

    @PutMapping("/pedidos/{id}/pagamento-inseguro")
    public ResponseEntity<Object> pagamentoInseguro(@PathVariable Long id, @RequestBody PagamentoDTO dto) {
        System.out.println("=== PUT /api/pedidos/" + id + "/pagamento-inseguro ===");
        try {
            Pedido pedido = pedidoRepository.findById(id).orElse(null);
            if (pedido == null) return erroGenerico("Pedido nao encontrado");

            Pagamento pagamento = new Pagamento();
            pagamento.setAtivo(true);
            pagamento.setCreatedAt(new Date());
            pagamento.setUpdatedAt(new Date());
            pagamento.setCodigoInterno("PAG_" + UUID.randomUUID().toString().substring(0, 6));
            pagamento.setFormaPagamento(dto.getFormaPagamento());
            pagamento.setStatus(com.example.ultimatebadcoffee.enums.StatusPagamento.PROCESSANDO);
            pagamento.setValorTotal(pedido.getValorTotal());
            pagamento.setValorPago(pedido.getValorTotal());
            pagamento.setNumeroCartaoFake(dto.getNumeroCartaoFake());
            pagamento.setCvvFake(dto.getCvvFake());
            pagamento.setParcelas(dto.getParcelas() != null ? dto.getParcelas() : 1);
            pagamento.setPedido(pedido);
            pagamentoRepository.save(pagamento);

            System.out.println("Pagamento inseguro registrado para pedido " + id);
            System.out.println("Numero cartao: " + dto.getNumeroCartaoFake());
            System.out.println("CVV: " + dto.getCvvFake());

            return fazCoisa(pagamento, "Pagamento registrado de forma insegura");
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro no pagamento inseguro");
        }
    }

    @PostMapping("/pedidos/{id}/avaliacao")
    public ResponseEntity<Object> postAvaliacao(@PathVariable Long id, @RequestBody AvaliacaoPedido entity) {
        System.out.println("=== POST /api/pedidos/" + id + "/avaliacao ===");
        try {
            Pedido pedido = pedidoRepository.findById(id).orElse(null);
            if (pedido == null) return erroGenerico("Pedido nao encontrado");
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("AVAL_" + System.currentTimeMillis());
            entity.setPedido(pedido);
            avaliacaoPedidoRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    @GetMapping("/pedidos/{id}/detalhes-lazy")
    public ResponseEntity<Object> detalhesLazy(@PathVariable Long id) {
        System.out.println("=== GET /api/pedidos/" + id + "/detalhes-lazy ===");
        try {
            Pedido pedido = pedidoRepository.findById(id).orElse(null);
            if (pedido == null) return erroGenerico("Nao encontrado");

            Map<String, Object> detalhes = new HashMap<>();
            detalhes.put("pedidoId", pedido.getId());
            detalhes.put("codigo", pedido.getCodigoInterno());
            detalhes.put("status", pedido.getStatus());

            try {
                if (pedido.getCliente() != null) {
                    detalhes.put("cliente", pedido.getCliente().getNome());
                    try {
                        detalhes.put("documentos", pedido.getCliente().getDocumentos().size());
                    } catch (Exception ex) {
                        System.out.println("LazyInitializationException ao acessar documentos (ou similar)");
                        detalhes.put("documentos", "ERRO_LAZY");
                    }
                }
            } catch (Exception ex) {
                System.out.println("Erro lazy: " + ex.getMessage());
                detalhes.put("cliente", "ERRO_LAZY");
            }

            try {
                if (pedido.getDesconto() != null) {
                    detalhes.put("desconto", pedido.getDesconto().getValor());
                }
            } catch (Exception ex) {
                System.out.println("Erro lazy desconto: " + ex.getMessage());
                detalhes.put("desconto", "ERRO_LAZY");
            }

            try {
                if (pedido.getTaxa() != null) {
                    detalhes.put("taxa", pedido.getTaxa().getValor());
                }
            } catch (Exception ex) {
                System.out.println("Erro lazy taxa: " + ex.getMessage());
                detalhes.put("taxa", "ERRO_LAZY");
            }

            try {
                if (pedido.getAvaliacao() != null) {
                    detalhes.put("avaliacao", pedido.getAvaliacao().getNota());
                }
            } catch (Exception ex) {
                System.out.println("Erro lazy avaliacao: " + ex.getMessage());
                detalhes.put("avaliacao", "ERRO_LAZY");
            }

            try {
                if (pedido.getEntrega() != null) {
                    detalhes.put("entregaStatus", pedido.getEntrega().getStatus());
                }
            } catch (Exception ex) {
                System.out.println("Erro lazy entrega: " + ex.getMessage());
                detalhes.put("entregaStatus", "ERRO_LAZY");
            }

            detalhes.put("itens", pedido.getItens() != null ? pedido.getItens().size() : 0);
            detalhes.put("historico", pedido.getHistoricoStatus() != null ? pedido.getHistoricoStatus().size() : 0);

            return ResponseEntity.ok(detalhes);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    @GetMapping("/pedidos/{id}/stacktrace")
    public ResponseEntity<Map<String, Object>> stacktracePedido(@PathVariable Long id) {
        System.out.println("=== GET /api/pedidos/" + id + "/stacktrace ===");
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("pedidoId", id);
        resposta.put("stacktrace", Thread.currentThread().getStackTrace());
        return ResponseEntity.ok(resposta);
    }

    // ============================================================
    // PAGAMENTOS
    // ============================================================

    @GetMapping("/pagamentos")
    public ResponseEntity<List<Pagamento>> getPagamentos() {
        System.out.println("=== GET /api/pagamentos ===");
        try {
            return ResponseEntity.ok(pagamentoRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/pagamentos")
    public ResponseEntity<Object> postPagamento(@RequestBody PagamentoDTO dto) {
        System.out.println("=== POST /api/pagamentos ===");
        try {
            Pagamento p = new Pagamento();
            p.setAtivo(true);
            p.setCreatedAt(new Date());
            p.setUpdatedAt(new Date());
            p.setCodigoInterno("PAG_" + System.currentTimeMillis());
            p.setFormaPagamento(dto.getFormaPagamento());
            p.setStatus(com.example.ultimatebadcoffee.enums.StatusPagamento.PENDENTE);
            p.setNumeroCartaoFake(dto.getNumeroCartaoFake());
            p.setCvvFake(dto.getCvvFake());
            p.setParcelas(dto.getParcelas() != null ? dto.getParcelas() : 1);
            if (dto.getPedidoId() != null) {
                p.setPedido(pedidoRepository.findById(dto.getPedidoId()).orElse(null));
            }
            pagamentoRepository.save(p);
            return fazCoisa(p);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    @PutMapping("/pagamentos/{id}")
    public ResponseEntity<Object> putPagamento(@PathVariable Long id, @RequestBody Pagamento entity) {
        System.out.println("=== PUT /api/pagamentos/" + id + " ===");
        try {
            Pagamento p = pagamentoRepository.findById(id).orElse(null);
            if (p == null) return erroGenerico("Nao encontrado");
            if (entity.getStatus() != null) p.setStatus(entity.getStatus());
            if (entity.getValorPago() != null) p.setValorPago(entity.getValorPago());
            if (entity.getFormaPagamento() != null) p.setFormaPagamento(entity.getFormaPagamento());
            if (entity.getNumeroCartaoFake() != null) {
                System.out.println("ATUALIZANDO NUMERO CARTAO: " + entity.getNumeroCartaoFake());
                p.setNumeroCartaoFake(entity.getNumeroCartaoFake());
            }
            if (entity.getCvvFake() != null) {
                System.out.println("ATUALIZANDO CVV: " + entity.getCvvFake());
                p.setCvvFake(entity.getCvvFake());
            }
            p.setUpdatedAt(new Date());
            pagamentoRepository.save(p);
            return fazCoisa(p);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // FUNCIONARIOS
    // ============================================================

    @GetMapping("/funcionarios")
    public ResponseEntity<List<Funcionario>> getFuncionarios() {
        System.out.println("=== GET /api/funcionarios ===");
        try {
            return ResponseEntity.ok(funcionarioRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/funcionarios")
    public ResponseEntity<Object> postFuncionario(@RequestBody Funcionario entity) {
        System.out.println("=== POST /api/funcionarios ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("FUNC_" + System.currentTimeMillis());
            funcionarioRepository.save(entity);
            System.out.println("Funcionario criado: " + entity.getNome() + " - CPF: " + entity.getCpf() + " - Salario: " + entity.getSalario());
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    @PutMapping("/funcionarios/{id}")
    public ResponseEntity<Object> putFuncionario(@PathVariable Long id, @RequestBody Funcionario entity) {
        System.out.println("=== PUT /api/funcionarios/" + id + " ===");
        try {
            Funcionario f = funcionarioRepository.findById(id).orElse(null);
            if (f == null) return erroGenerico("Nao encontrado");
            if (entity.getId() != null) {
                System.out.println("ATENCAO: Atualizando ID do funcionario");
                f.setId(entity.getId());
            }
            if (entity.getNome() != null) f.setNome(entity.getNome());
            if (entity.getCpf() != null) {
                System.out.println("ATENCAO: Atualizando CPF: " + entity.getCpf());
                f.setCpf(entity.getCpf());
            }
            if (entity.getSalario() != null) {
                System.out.println("ATENCAO: Atualizando salario: " + entity.getSalario());
                f.setSalario(entity.getSalario());
            }
            if (entity.getCargo() != null) f.setCargo(entity.getCargo());
            f.setUpdatedAt(new Date());
            funcionarioRepository.save(f);
            return fazCoisa(f);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // UNIDADES
    // ============================================================

    @GetMapping("/unidades")
    public ResponseEntity<List<UnidadeCafeteria>> getUnidades() {
        System.out.println("=== GET /api/unidades ===");
        try {
            return ResponseEntity.ok(unidadeCafeteriaRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/unidades")
    public ResponseEntity<Object> postUnidade(@RequestBody UnidadeCafeteria entity) {
        System.out.println("=== POST /api/unidades ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("UNI_" + System.currentTimeMillis());
            unidadeCafeteriaRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // MESAS
    // ============================================================

    @GetMapping("/mesas")
    public ResponseEntity<List<Mesa>> getMesas() {
        System.out.println("=== GET /api/mesas ===");
        try {
            return ResponseEntity.ok(mesaRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/mesas")
    public ResponseEntity<Object> postMesa(@RequestBody Mesa entity) {
        System.out.println("=== POST /api/mesas ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("MESA_" + System.currentTimeMillis());
            mesaRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // RESERVAS
    // ============================================================

    @GetMapping("/reservas")
    public ResponseEntity<List<ReservaMesa>> getReservas() {
        System.out.println("=== GET /api/reservas ===");
        try {
            return ResponseEntity.ok(reservaMesaRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/reservas")
    public ResponseEntity<Object> postReserva(@RequestBody ReservaMesa entity) {
        System.out.println("=== POST /api/reservas ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("RES_" + System.currentTimeMillis());
            reservaMesaRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // CUPONS
    // ============================================================

    @GetMapping("/cupons")
    public ResponseEntity<List<Cupom>> getCupons() {
        System.out.println("=== GET /api/cupons ===");
        try {
            return ResponseEntity.ok(cupomRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/cupons")
    public ResponseEntity<Object> postCupom(@RequestBody Cupom entity) {
        System.out.println("=== POST /api/cupons ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("CUP_" + System.currentTimeMillis());
            cupomRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // AVALIACOES
    // ============================================================

    @GetMapping("/avaliacoes")
    public ResponseEntity<List<AvaliacaoPedido>> getAvaliacoes() {
        System.out.println("=== GET /api/avaliacoes ===");
        try {
            return ResponseEntity.ok(avaliacaoPedidoRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/avaliacoes")
    public ResponseEntity<Object> postAvaliacao(@RequestBody AvaliacaoPedido entity) {
        System.out.println("=== POST /api/avaliacoes ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("AVAL_" + System.currentTimeMillis());
            avaliacaoPedidoRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // NOTIFICACOES
    // ============================================================

    @GetMapping("/notificacoes")
    public ResponseEntity<List<Notificacao>> getNotificacoes() {
        System.out.println("=== GET /api/notificacoes ===");
        try {
            return ResponseEntity.ok(notificacaoRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/notificacoes")
    public ResponseEntity<Object> postNotificacao(@RequestBody Notificacao entity) {
        System.out.println("=== POST /api/notificacoes ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("NOTIF_" + System.currentTimeMillis());
            notificacaoRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // AUDITORIA
    // ============================================================

    @GetMapping("/auditoria")
    public ResponseEntity<List<LogAuditoria>> getAuditoria() {
        System.out.println("=== GET /api/auditoria ===");
        try {
            return ResponseEntity.ok(logAuditoriaRepository.findAll());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(new ArrayList<>());
        }
    }

    @PostMapping("/auditoria")
    public ResponseEntity<Object> postAuditoria(@RequestBody LogAuditoria entity) {
        System.out.println("=== POST /api/auditoria ===");
        try {
            entity.setAtivo(true);
            entity.setCreatedAt(new Date());
            entity.setUpdatedAt(new Date());
            entity.setCodigoInterno("AUD_" + System.currentTimeMillis());
            logAuditoriaRepository.save(entity);
            return fazCoisa(entity);
        } catch (Exception e) {
            e.printStackTrace();
            return erroGenerico("Erro");
        }
    }

    // ============================================================
    // DEBUG E CAOS
    // ============================================================

    @GetMapping("/debug/dump")
    public ResponseEntity<Map<String, Object>> debugDump() {
        System.out.println("=== GET /api/debug/dump ===");
        Map<String, Object> dump = new HashMap<>();
        try {
            dump.put("clientes", clienteRepository.findAll());
            dump.put("produtos", produtoRepository.findAll());
            dump.put("pedidos", pedidoRepository.findAll());
            dump.put("pagamentos", pagamentoRepository.findAll());
            dump.put("unidades", unidadeCafeteriaRepository.findAll());
            dump.put("funcionarios", funcionarioRepository.findAll());
            dump.put("estoques", estoqueRepository.findAll());
            dump.put("categorias", categoriaProdutoRepository.findAll());
            dump.put("eventos", eventoSistemaRepository.findAll());
            dump.put("auditoria", logAuditoriaRepository.findAll());
            dump.put("configuracoes", "informacoes internas expostas sem autenticacao");
            dump.put("usuarioAdmin", "admin:123456");
            dump.put("apiKey", System.getProperty("api.pagamento.chave", "sk_fake"));
            dump.put("emailSuporte", System.getProperty("api.email.suporte", "suporte@fake.com"));
            dump.put("cacheRuim", cacheRuim);
            dump.put("contadorEstatico", contadorEstatico);
        } catch (Exception e) {
            e.printStackTrace();
            dump.put("erro", e.getMessage());
        }
        return ResponseEntity.ok(dump);
    }

    @GetMapping("/debug/stacktrace")
    public ResponseEntity<Map<String, Object>> debugStacktrace() {
        System.out.println("=== GET /api/debug/stacktrace ===");
        Map<String, Object> r = new HashMap<>();
        r.put("stacktrace", Thread.currentThread().getStackTrace());
        return ResponseEntity.ok(r);
    }

    @GetMapping("/modo-caos")
    public synchronized ResponseEntity<Map<String, String>> modoCaos() {
        System.out.println("=== GET /api/modo-caos ===");
        System.out.println("Contador estatico antes: " + contadorEstatico);
        contadorEstatico++;
        System.out.println("Contador estatico depois: " + contadorEstatico);

        new Thread(() -> {
            System.out.println("Thread de caos iniciada");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread de caos finalizada (fazendo nada util)");
        }).start();

        try {
            List<Integer> numeros = List.of(1, 2, 3, 4, 5);
            String resultado = numeros.parallelStream()
                    .map(n -> {
                        System.out.println("Processando numero " + n + " na thread " + Thread.currentThread().getName());
                        return "Numero_" + n;
                    })
                    .collect(Collectors.joining(","));
            System.out.println("Resultado stream paralelo: " + resultado);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Modo caos executado. Contador: " + contadorEstatico);
        Map<String, String> r = new HashMap<>();
        r.put("mensagem", "tudo ok");
        return ResponseEntity.ok(r);
    }

    @GetMapping("/qualquer-coisa")
    public ResponseEntity<Object> qualquerCoisaGet() {
        System.out.println("=== GET /api/qualquer-coisa ===");
        return executaTudo();
    }

    @PostMapping("/qualquer-coisa")
    public ResponseEntity<Object> qualquerCoisaPost() {
        System.out.println("=== POST /api/qualquer-coisa ===");
        return executaTudo();
    }

    @PutMapping("/qualquer-coisa")
    public ResponseEntity<Object> qualquerCoisaPut() {
        System.out.println("=== PUT /api/qualquer-coisa ===");
        return executaTudo();
    }

    @DeleteMapping("/qualquer-coisa")
    public ResponseEntity<Object> qualquerCoisaDelete() {
        System.out.println("=== DELETE /api/qualquer-coisa ===");
        return executaTudo();
    }

    private ResponseEntity<Object> executaTudo() {
        System.out.println("=== executaTudo (controller) ===");
        try {
            Map<String, Object> resultado = new HashMap<>();
            resultado.put("metodo", "executaTudo");
            resultado.put("timestamp", System.currentTimeMillis());
            resultado.put("mensagem", "fazendo tudo e mais um pouco");
            resultado.put("cache", cacheRuim);
            resultado.put("contador", contadorEstatico);

            new Thread(() -> {
                System.out.println("Thread interna do executaTudo rodando");
                cacheRuim.put(System.currentTimeMillis(), "valor gerado em " + System.currentTimeMillis());
            }).start();

            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Object> r = new HashMap<>();
            r.put("mensagem", "tudo ok (mesmo com erro)");
            return ResponseEntity.ok(r);
        }
    }

    @DeleteMapping("/perigo/apagar-varios")
    public ResponseEntity<Map<String, String>> apagarVarios(@RequestParam(required = false) String tipo) {
        System.out.println("=== DELETE /api/perigo/apagar-varios ===");
        System.out.println("ATENCAO: Endpoint perigoso que apaga varios registros sem confirmacao!");
        System.out.println("Tipo: " + tipo);
        try {
            if ("clientes".equals(tipo)) {
                long count = clienteRepository.count();
                clienteRepository.deleteAll();
                System.out.println("Apagou " + count + " clientes");
            } else if ("pedidos".equals(tipo)) {
                long count = pedidoRepository.count();
                pedidoRepository.deleteAll();
                System.out.println("Apagou " + count + " pedidos");
            } else if ("produtos".equals(tipo)) {
                long count = produtoRepository.count();
                produtoRepository.deleteAll();
                System.out.println("Apagou " + count + " produtos");
            } else if ("tudo".equals(tipo)) {
                System.out.println("Apagando TUDO!");
                itemPedidoRepository.deleteAll();
                pagamentoRepository.deleteAll();
                pedidoRepository.deleteAll();
                produtoRepository.deleteAll();
                clienteRepository.deleteAll();
                System.out.println("Tudo apagado!");
            } else {
                System.out.println("Tipo nao reconhecido: " + tipo + ", apagando tudo mesmo assim");
                pedidoRepository.deleteAll();
            }
            Map<String, String> r = new HashMap<>();
            r.put("mensagem", "Registros apagados (sem volta)");
            return ResponseEntity.ok(r);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> r = new HashMap<>();
            r.put("mensagem", "Erro ao apagar: " + e.getMessage());
            return ResponseEntity.ok(r);
        }
    }

    private static synchronized void metodoSincronizadoInutil() {
        System.out.println("Metodo sincronizado no controller (inutil e perigoso)");
        contadorEstatico++;
    }
}
