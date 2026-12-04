package Menus;

import Arquivos.BancoDeDados;
import Excecoes.ArquivoVazioException;
import Excecoes.AssociadoVendaException;
import Excecoes.CodigoDesconhecidoException;
import Excecoes.PalavraInvalidaException;
import Excecoes.VendaInvalidaException;
import Modelos.Cliente;
import Modelos.Dado;
import Modelos.ItemDeVenda;
import Modelos.Produto;
import Modelos.Venda;
import Modelos.VendaPrazo;
import Modelos.VendaVista;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Menu {
    private static final String PRODUTO = "produto";
    private static final String CLIENTE = "cliente";

    private final BancoDeDados banco;
    private final Entrada entrada;

    public Menu(BancoDeDados banco, Entrada entrada) {
        this.banco = banco;
        this.entrada = entrada;
    }

    // ===================== MENU PRINCIPAL =====================

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n========== CONTROLE DE VENDAS ==========");
            System.out.println("1 - Manutenção de produtos");
            System.out.println("2 - Manutenção de clientes");
            System.out.println("3 - Realizar venda");
            System.out.println("4 - Consultas");
            System.out.println("0 - Sair");
            opcao = entrada.lerInteiro("Opção: ");

            switch (opcao) {
                case 1 -> menuManutencao(PRODUTO);
                case 2 -> menuManutencao(CLIENTE);
                case 3 -> realizarVenda();
                case 4 -> menuConsultas();
                case 0 -> System.out.println("Encerrando a aplicação...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    // ===================== MANUTENÇÃO (PRODUTOS / CLIENTES) =====================

    private void menuManutencao(String rota) {
        String titulo = rota.equals(PRODUTO) ? "PRODUTOS" : "CLIENTES";
        String nome = rota.equals(PRODUTO) ? "produto" : "cliente";
        int opcao;

        do {
            System.out.println("\n------ MANUTENÇÃO DE " + titulo + " ------");
            System.out.println("1 - Cadastrar " + nome);
            System.out.println("2 - Consultar " + nome);
            System.out.println("3 - Excluir " + nome);
            System.out.println("4 - Alterar " + nome);
            System.out.println("0 - Voltar");
            opcao = entrada.lerInteiro("Opção: ");

            try {
                switch (opcao) {
                    case 1 -> cadastrar(rota);
                    case 2 -> consultar(rota);
                    case 3 -> excluir(rota);
                    case 4 -> alterar(rota);
                    case 0 -> { }
                    default -> System.out.println("Opção inválida!");
                }
            } catch (CodigoDesconhecidoException | AssociadoVendaException | PalavraInvalidaException erro) {
                System.out.println("Erro: " + erro.getMessage());
            } catch (ArquivoVazioException erro) {
                System.out.println("Erro: nenhum " + nome + " cadastrado.");
            } catch (IOException erro) {
                System.out.println("Erro de arquivo: " + erro.getMessage());
            }
        } while (opcao != 0);
    }

    private void cadastrar(String rota) throws IOException {
        Dado dado = rota.equals(PRODUTO) ? lerProduto() : lerCliente();
        banco.cadastrar(rota, dado);
        System.out.println("Cadastro realizado! Código gerado: " + dado.getCodigo());
    }

    private void consultar(String rota) throws IOException {
        int codigo = entrada.lerInteiro("Código: ");
        exibir(rota, codigo);
    }

    private void excluir(String rota) throws IOException {
        int codigo = entrada.lerInteiro("Código: ");
        exibir(rota, codigo);

        if (entrada.confirmar("Confirma a exclusão?")) {
            banco.excluir(rota, codigo);
            System.out.println("Exclusão realizada!");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }

    private void alterar(String rota) throws IOException {
        int codigo = entrada.lerInteiro("Código: ");
        exibir(rota, codigo);

        System.out.println("Informe os novos dados:");
        Dado novoDado = rota.equals(PRODUTO) ? lerProduto() : lerCliente();
        banco.alterar(rota, codigo, novoDado);
        System.out.println("Alteração realizada!");
    }

    private Produto lerProduto() {
        String descricao = entrada.lerTexto("Descrição (máx. 30 caracteres): ");
        double valorCompra = entrada.lerValor("Valor de compra: ");
        double valorVenda = entrada.lerValor("Valor de venda: ");
        int qntEstoque = entrada.lerInteiroMinimo("Quantidade em estoque: ", 0);
        int estoqueMin = entrada.lerInteiroMinimo("Estoque mínimo: ", 0);
        return new Produto(descricao, valorCompra, valorVenda, qntEstoque, estoqueMin);
    }

    private Cliente lerCliente() {
        String nome = entrada.lerTexto("Nome: ");
        String endereco = entrada.lerTexto("Endereço: ");
        String telefone = entrada.lerTexto("Telefone: ");
        return new Cliente(nome, endereco, telefone);
    }

    private void exibir(String rota, int codigo) throws IOException {
        if (rota.equals(PRODUTO)) {
            exibirProduto(banco.getProdutos().buscar(codigo));
        } else {
            exibirCliente(buscarCliente(codigo));
        }
    }

    private void exibirProduto(Produto p) {
        System.out.println("\nCódigo.........: " + p.getCodigo());
        System.out.println("Descrição......: " + p.getDescricao());
        System.out.println("Valor de compra: " + moeda(p.getValorCompra()));
        System.out.println("Valor de venda.: " + moeda(p.getValorVenda()));
        System.out.println("Estoque atual..: " + p.getQntEstoque());
        System.out.println("Estoque mínimo.: " + p.getEstoqueMin());
    }

    private void exibirCliente(Cliente c) {
        System.out.println("\nCódigo..: " + c.getCodigo());
        System.out.println("Nome....: " + c.getNome());
        System.out.println("Endereço: " + c.getEndereco());
        System.out.println("Telefone: " + c.getTelefone());
    }

    private Cliente buscarCliente(int codigo) throws IOException {
        for (Dado dado : banco.getClientes().getDadosArquivo()) {
            if (dado.getCodigo() == codigo) return (Cliente) dado;
        }
        throw new CodigoDesconhecidoException("Cliente não encontrado no banco de dados");
    }

    // ===================== VENDAS =====================

    private void realizarVenda() {
        System.out.println("\n------ REALIZAR VENDA ------");
        System.out.println("Data da venda: " + LocalDate.now().format(Entrada.FORMATO_DATA));

        try {
            Venda venda = lerCabecalhoVenda();
            if (venda == null) return;

            String notaFiscal = banco.verificarVenda(venda);

            List<ItemDeVenda> itens = lerItensVenda();
            if (itens.isEmpty()) {
                System.out.println("Nenhum produto informado. Venda cancelada.");
                return;
            }

            exibirResumoVenda(venda, itens);
            if (!entrada.confirmar("Confirma a venda?")) {
                System.out.println("Venda cancelada.");
                return;
            }

            banco.vender(notaFiscal, itens);
            System.out.println("Venda Nº " + venda.getCodigo() + " realizada com sucesso!");
        } catch (VendaInvalidaException | CodigoDesconhecidoException erro) {
            System.out.println("Erro: " + erro.getMessage());
        } catch (ArquivoVazioException erro) {
            System.out.println("Erro: não há cadastros suficientes para realizar a venda.");
        } catch (IOException erro) {
            System.out.println("Erro de arquivo: " + erro.getMessage());
        }
    }

    /** Lê o tipo da venda e, se for a prazo, o cliente e o vencimento. Retorna null se o usuário cancelar. */
    private Venda lerCabecalhoVenda() throws IOException {
        System.out.println("Tipo da venda:");
        System.out.println("1 - À vista");
        System.out.println("2 - A prazo");
        System.out.println("0 - Cancelar");

        while (true) {
            int tipo = entrada.lerInteiro("Opção: ");
            switch (tipo) {
                case 0:
                    System.out.println("Venda cancelada.");
                    return null;
                case 1:
                    return new VendaVista();
                case 2:
                    return lerVendaPrazo();
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    private Venda lerVendaPrazo() throws IOException {
        Cliente cliente;
        while (true) {
            int codigo = entrada.lerInteiro("Código do cliente (0 para cancelar): ");
            if (codigo == 0) {
                System.out.println("Venda cancelada.");
                return null;
            }
            try {
                cliente = buscarCliente(codigo);
                break;
            } catch (CodigoDesconhecidoException erro) {
                System.out.println("Erro: " + erro.getMessage());
            } catch (ArquivoVazioException erro) {
                System.out.println("Erro: nenhum cliente cadastrado. Cadastre o cliente antes da venda a prazo.");
                return null;
            }
        }
        System.out.println("Cliente: " + cliente.getNome());

        LocalDate hoje = LocalDate.now();
        LocalDate vencimento;
        while (true) {
            vencimento = entrada.lerData("Data de vencimento (dd/MM/aaaa): ");
            if (!vencimento.isBefore(hoje)) break;
            System.out.println("O vencimento deve ser igual ou posterior à data da venda!");
        }

        return new VendaPrazo(vencimento.format(Entrada.FORMATO_DATA), cliente.getCodigo());
    }

    /** Lê os produtos da nota; o mesmo produto informado de novo tem a quantidade somada na mesma linha. */
    private List<ItemDeVenda> lerItensVenda() throws IOException {
        List<ItemDeVenda> itens = new ArrayList<>();
        System.out.println("\nInforme os produtos da venda (código 0 para finalizar).");

        while (true) {
            int codigo = entrada.lerInteiro("\nCódigo do produto: ");
            if (codigo == 0) break;

            Produto produto;
            try {
                produto = banco.getProdutos().buscar(codigo);
            } catch (CodigoDesconhecidoException erro) {
                System.out.println("Erro: " + erro.getMessage());
                continue;
            }

            ItemDeVenda existente = null;
            for (ItemDeVenda item : itens) {
                if (item.getCodigoProduto() == codigo) {
                    existente = item;
                    break;
                }
            }
            int jaNaNota = (existente == null) ? 0 : existente.getQntVendida();
            int disponivel = produto.getQntEstoque() - jaNaNota;

            System.out.println("Produto: " + produto.getDescricao() + " | Preço: " + moeda(produto.getValorVenda())
                    + " | Disponível: " + disponivel);

            if (disponivel <= 0) {
                System.out.println("Produto sem estoque disponível!");
                continue;
            }

            int quantidade = entrada.lerInteiroMinimo("Quantidade: ", 1);
            if (quantidade > disponivel) {
                System.out.println("Estoque insuficiente! Disponível: " + disponivel);
                continue;
            }

            if (existente != null) {
                existente.setQntVendida(jaNaNota + quantidade);
            } else {
                itens.add(new ItemDeVenda(codigo, quantidade, produto.getValorVenda()));
            }
            System.out.println("Produto adicionado à nota.");
        }

        return itens;
    }

    private void exibirResumoVenda(Venda venda, List<ItemDeVenda> itens) throws IOException {
        System.out.println("\n------ RESUMO DA VENDA Nº " + venda.getCodigo() + " ------");
        System.out.println("Tipo: " + (venda.getTipo().equals("Vista") ? "À vista" : "A prazo"));
        if (venda.getTipo().equals("Prazo")) {
            System.out.println("Cliente: " + venda.getCodigoCliente()
                    + " | Vencimento: " + venda.getDataVencimento().format(Entrada.FORMATO_DATA));
        }

        double total = 0;
        for (ItemDeVenda item : itens) {
            Produto produto = banco.getProdutos().buscar(item.getCodigoProduto());
            double subtotal = item.getQntVendida() * item.getPrecoPago();
            total += subtotal;
            System.out.printf(Locale.of("pt", "BR"), "%-30s %4d x %10s = %10s%n",
                    produto.getDescricao(), item.getQntVendida(), moeda(item.getPrecoPago()), moeda(subtotal));
        }
        System.out.println("TOTAL: " + moeda(total));
    }

    // ===================== CONSULTAS =====================

    private void menuConsultas() {
        int opcao;
        do {
            System.out.println("\n------ CONSULTAS ------");
            System.out.println("1 - Vendas realizadas em um período");
            System.out.println("2 - Produtos com estoque abaixo do mínimo");
            System.out.println("0 - Voltar");
            opcao = entrada.lerInteiro("Opção: ");

            try {
                switch (opcao) {
                    case 1 -> consultarVendasPeriodo();
                    case 2 -> consultarProdutosIrregulares();
                    case 0 -> { }
                    default -> System.out.println("Opção inválida!");
                }
            } catch (IOException erro) {
                System.out.println("Erro de arquivo: " + erro.getMessage());
            }
        } while (opcao != 0);
    }

    private void consultarVendasPeriodo() throws IOException {
        LocalDate inicio = entrada.lerData("Data inicial (dd/MM/aaaa): ");
        LocalDate fim = entrada.lerData("Data final (dd/MM/aaaa): ");
        if (fim.isBefore(inicio)) {
            System.out.println("A data final deve ser igual ou posterior à data inicial!");
            return;
        }

        List<String> vendas;
        try {
            vendas = banco.consultarVendasPeriodo(inicio, fim);
        } catch (ArquivoVazioException erro) {
            vendas = new ArrayList<>();
        }

        if (vendas.isEmpty()) {
            System.out.println("Nenhuma venda realizada no período.");
            return;
        }

        System.out.println("\nVendas realizadas no período:");
        for (String venda : vendas) {
            String[] atributos = venda.split(";");
            System.out.println("Venda Nº " + atributos[0] + " - " + atributos[1] + " - "
                    + (atributos[2].equals("Vista") ? "À vista" : "A prazo"));
        }
    }

    private void consultarProdutosIrregulares() throws IOException {
        List<String> produtos;
        try {
            produtos = banco.consultarProdutosIrregulares();
        } catch (ArquivoVazioException erro) {
            produtos = new ArrayList<>();
        }

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto com estoque abaixo do mínimo.");
            return;
        }

        System.out.println("\nProdutos com estoque abaixo do mínimo:");
        for (String produto : produtos) {
            String[] atributos = produto.split(";");
            System.out.println("Código " + atributos[0] + " - " + atributos[1]
                    + " (estoque: " + atributos[4] + ", mínimo: " + atributos[5] + ")");
        }
    }

    // ===================== AUXILIARES =====================

    private static String moeda(double valor) {
        return String.format(Locale.of("pt", "BR"), "R$ %.2f", valor);
    }
}
