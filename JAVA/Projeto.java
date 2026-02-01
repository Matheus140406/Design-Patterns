// 1. A Interface (O Contrato)
interface Investimento {
    double calcularRetorno(double valor);
}

// 2. As Estratégias (Implementações)
class InvestimentoModerado implements Investimento {
    public double calcularRetorno(double valor) { return valor * 0.05; }
}

class InvestimentoArrojado implements Investimento {
    public double calcularRetorno(double valor) { return valor * 0.12; }
}

// 3. O Contexto (Quem usa o padrão)
class ContaBancaria {
    private Investimento investimento;

    public void setInvestimento(Investimento investimento) {
        this.investimento = investimento;
    }

    public void realizarInvestimento(double valor) {
        double retorno = investimento.calcularRetorno(valor);
        System.out.println("Retorno do investimento: R$ " + retorno);
    }
}
// 1. A Interface da Estratégia
public interface ValidadorDocumento {
    boolean validar(String documento);
}

// 2. Implementação 1 (Strategy A)
@Component("validadorCPF")
public class ValidadorCPF implements ValidadorDocumento {
    public boolean validar(String documento) {
        // Lógica de validação de CPF
        return documento.length() == 11;
    }
}

// 3. Implementação 2 (Strategy B)
@Component("validadorCNPJ")
public class ValidadorCNPJ implements ValidadorDocumento {
    public boolean validar(String documento) {
        // Lógica de validação de CNPJ
        return documento.length() == 14;
    }
}@Service
public class ClienteService {

    // O Spring injeta todas as implementações em um Map automaticamente!
    @Autowired
    private Map<String, ValidadorDocumento> validadores;

    public void cadastrarCliente(String documento, String tipo) {
        // Define qual estratégia usar dinamicamente
        String beanName = tipo.equals("PF") ? "validadorCPF" : "validadorCNPJ";
        ValidadorDocumento validador = validadores.get(beanName);
        
        if (validador.validar(documento)) {
            System.out.println("Documento válido! Salvando...");
        }
    }
}