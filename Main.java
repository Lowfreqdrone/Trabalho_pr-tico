import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

class Tarefa{
	String nomeTarefa;
	boolean concluida;

	public Tarefa(String nomeTarefa){
		this.nomeTarefa = nomeTarefa;
		this.concluida = false;
	}

    @Override
    public String toString(){
		String status = concluida ? "Concluido" : "Pendente";
        return nomeTarefa + " - " + status;
    }
}

public class Main
{

    static Scanner Scanner = new Scanner(System.in);
	private static ArrayList<Tarefa> tarefas = new ArrayList<>();
	public static void main(String[] args) {

		int op = -1;
		do{
			try{
				System.out.println("===== LISTA DE TAREFAS =====");
				System.out.println("1. Criar tarefa");
				System.out.println("2. Editar tarefa");
				System.out.println("3. Deletar tarefa");
				System.out.println("4. Listar tarefas");
				System.out.println("5. Concluir tarefa");
				System.out.println("0. Sair do programa");
				System.out.println("Digite: ");
				op = Scanner.nextInt();
				Scanner.nextLine();

				switch(op){
					case 1:
						criarTarefa();
						break;
					case 2:
						editarTarefa();
						break;
					case 3:
						deletarTarefa();
						break;
					case 4:
						listarTarefa();
						break;
					case 5:
						concluirTarefa();
						break;
					default:
						break;
				}
			} catch(InputMismatchException e){
				System.out.println("Comando inválido, digite um número de 0 a 5.");
				Scanner.nextLine();
				op = -1;
				continue;

			}
		}while(op != 0);

        Scanner.close();
	}

    public static void criarTarefa(){
		String nomeTarefa;
		System.out.println("Digite o nome da tarefa: ");
		do{
			nomeTarefa = Scanner.next();
		}while(nomeTarefa == null);
		tarefas.add(new Tarefa(nomeTarefa));
		System.out.println("Tarefa criada!");
	}
	public static void editarTarefa(){
		if(tarefas.isEmpty()){
			System.out.println("Nao há nenhuma tarefa aqui, legal!");
			return;
		}

		int tarefaIndex = -1;
		boolean escolhido = false;
		System.out.println("Digite o número da tarefa que deseja editar: ");
		for(int i = 0; i < tarefas.size();i++){
			System.out.println("[" + (i+1) + "] - " + tarefas.get(i));
		}
		do{
			try{
				tarefaIndex = Scanner.nextInt() - 1;
				Scanner.nextLine();
				if(tarefaIndex >= tarefas.size() || tarefaIndex < 0){
					System.out.println("Selecione um número válido");
					Scanner.nextLine();
				}else{
					escolhido = true;
				}
			} catch (InputMismatchException e){
				System.out.println("Selecione um número válido. ");
				Scanner.nextLine();
			}
		}while(!escolhido);
		String novoNome;
		System.out.println("Escolha o novo nome para a tarefa: ");
		do{
			novoNome = Scanner.nextLine();
			if(novoNome.isEmpty()){
				System.out.println("O nome da tarefa não pode estar vazio.");
			}

		}while(novoNome.isEmpty());

		tarefas.get(tarefaIndex).nomeTarefa = novoNome;
		tarefas.get(tarefaIndex).concluida = false;
		System.out.println("Tarefa alterada com sucesso!");
	}

	public static void deletarTarefa(){
		int indexDel;
		boolean terminou = false;
		if(tarefas.isEmpty()){
			System.out.println("Nao há nenhuma tarefa aqui, legal!");
			terminou = true;
			return;
		}
		System.out.println("Digite o número da tarefa que deseja deletar: ");
		for(int i = 0; i < tarefas.size();i++){
			System.out.println("[" + (i+1) + "] - " + tarefas.get(i));
		}
		do{
			try{
				indexDel = Scanner.nextInt() - 1;
				if(indexDel > tarefas.size() || indexDel < 0){
					System.out.println("Selecione um número válido");
					Scanner.nextLine();
				} else{
				tarefas.remove(indexDel);
				System.out.println("Tarefa deletada com sucesso!");
				terminou = true;
				}
				
			}catch(InputMismatchException e){
				System.out.println("Selecione um número válido. ");
				Scanner.nextLine();
			}
		}while(!terminou);
	}
	public static void listarTarefa(){
		if(tarefas.isEmpty()){
			System.out.println("Nao há nenhuma tarefa aqui, legal!");
			return;
		}else{
			for(int i = 0; i < tarefas.size();i++){
				System.out.println("[" + (i+1) + "]: " + tarefas.get(i));
			}
		}
	}
	public static void concluirTarefa(){
		boolean selecionado = false;
		int concluirIndex = -1;
		for(int i = 0; i < tarefas.size();i++){
			System.out.println("[" + (i+1) + "] - " + tarefas.get(i));
		}
		
		System.out.println("Digite o número da tarefa que deseja marcar como concluída: ");
		do{
			try{
				concluirIndex = Scanner.nextInt() - 1;
				Scanner.nextLine();
				if(concluirIndex < 0 || concluirIndex >= tarefas.size()){
					System.out.println("Selecione um número válido");
				}else{
					selecionado =  true;
				}
			}catch(InputMismatchException e){
				System.out.println("Selecione um número válido");
				Scanner.nextLine();
			}
		}while(!selecionado);
		tarefas.get(concluirIndex).concluida = true;
		System.out.println("Tarefa concluída! Boa!");
	}
}