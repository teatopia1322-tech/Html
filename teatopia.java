package Html;

import java.util.Scanner;


public class teatopia {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);


		String rotina = "• 08:00 - Café da manhã\n• 10:00 - Ler um livro\n";
		int qtdAtividades = 2;
		String sons = "ligados";
		int volume = 5;
		int entrou = 0; 
		int inicio;
		int opcao;




		while (entrou == 0) {
			System.out.println("\n🟥                                  🟩\n");
			System.out.println("            🧩 TEATOPIA");
			System.out.println("       Sua rotina no seu ritmo!\n");
			System.out.println("1 - Entrar\n2 - Cadastro\n0 - Fechar programa\n");
			System.out.println("🟦                                  🟨");
			System.out.print("Escolha: ");
			inicio = sc.nextInt();
			sc.nextLine();


			if (inicio == 1) {
				System.out.println("\n---------- BEM-VINDO DE VOLTA! ----------");
				System.out.print("E-mail: ");
				String email = sc.nextLine();
				System.out.print("Senha: ");
				String senha = sc.nextLine();


				if (email.equals("") || senha.equals("")) {
					System.out.println("Preencha o e-mail e a senha.");
				} else {
					entrou = 1;
					System.out.println("Login feito com sucesso!");
				}


			} else if (inicio == 2) {
				System.out.println("\n---------- CRIE SUA CONTA! ----------");
				System.out.print("Nome: ");
				String nome = sc.nextLine();
				System.out.print("E-mail: ");
				String email = sc.nextLine();
				System.out.print("Senha: ");
				String senha = sc.nextLine();
				System.out.print("Confirmar senha: ");
				String confirmar = sc.nextLine();


				if (nome.equals("") || email.equals("") || senha.equals("")) {
					System.out.println("Preencha todos os campos.");
				} else if (!senha.equals(confirmar)) {
					System.out.println("As senhas não são iguais.");
				} else {
					entrou = 1;
					System.out.println("Conta criada com sucesso! Olá, " + nome + "!");
				}


			} else if (inicio == 0) {
				System.out.println("Até logo!");
				System.exit(0);
			} else {
				System.out.println("Opção inválida.");
			}
		}


		do {
			System.out.println("\n================ 🧩 TEATOPIA ================");
			System.out.println("1 - 📅 Minha Rotina\n2 - 🛟 Recursos de Apoio\n3 - 💙 Mais sobre TEA\n4 - 👥 Sobre nós\n0 - Fechar programa");
			System.out.print("Escolha: ");
			opcao = sc.nextInt();
			sc.nextLine();


			if (opcao == 1) {
				
				int escolha;
				do {
					System.out.println("\n---------- 📅 MINHA ROTINA ----------");
					System.out.println("Atividades do dia:");
					if (qtdAtividades == 0) {
						System.out.println("Nenhuma atividade ainda.");
					} else {
						System.out.print(rotina);
						System.out.println("Total de atividades: " + qtdAtividades);
					}
					System.out.println("\n1 - ➕ Adicionar atividades\n2 - 🗑️ Limpar rotina\n0 - Voltar");
					System.out.print("Escolha: ");
					escolha = sc.nextInt();
					sc.nextLine();


					if (escolha == 1) {
						System.out.print("Quantas atividades quer adicionar? ");
						int quantas = sc.nextInt();
						sc.nextLine();
						for (int i = 1; i <= quantas; i++) {
							System.out.print("Horário da atividade " + i + " (ex.: 08:00): ");
							String horario = sc.nextLine();
							System.out.print("Nome da atividade " + i + ": ");
							String atividade = sc.nextLine();
							rotina = rotina + "• " + horario + " - " + atividade + "\n";
							qtdAtividades++;
						}
					} else if (escolha == 2) {
						rotina = "";
						qtdAtividades = 0;
						System.out.println("Rotina limpa.");
					} else if (escolha != 0) {
						System.out.println("Opção inválida.");
					}
				} while (escolha != 0);


			} else if (opcao == 2) {
				
				int escolha;
				do {
					System.out.println("\n---------- 🛟 RECURSOS DE APOIO ----------");
					System.out.println("🔊 Sons: " + sons + "   |   Volume: " + volume + " (0 a 10)");
					System.out.println("\n1 - Ativar / desativar sons\n2 - Mudar volume\n3 - Sair da conta\n0 - Voltar");
					System.out.print("Escolha: ");
					escolha = sc.nextInt();
					sc.nextLine();


					if (escolha == 1) {
						if (sons.equals("ligados")) {
							sons = "desligados";
						} else {
							sons = "ligados";
						}
						System.out.println("Sons " + sons + ".");
					} else if (escolha == 2) {
						System.out.print("Novo volume (0 a 10): ");
						int novo = sc.nextInt();
						sc.nextLine();
						if (novo >= 0 && novo <= 10) {
							volume = novo;
							System.out.println("Volume: " + volume);
						} else {
							System.out.println("Digite um número de 0 a 10.");
						}
					} else if(escolha ==3) {
						System.out.println("Quer mesmo sair da conta?.");
						System.out.println("Sim1                  Não2");
						int esco = sc.nextInt();
						if(esco == 1) {
						entrou = 0;
						System.out.println("Você saiu da conta.");
						break;
					} else if (esco != 2) {
						System.out.println("Opção inválida.");
					}
					
					
					}else if (escolha != 0) {
						System.out.println("Opção inválida.");
					}
				} while (escolha != 0);


			} else if (opcao == 3) {
				
				System.out.println("\n---------- 💙 MAIS SOBRE TEA ----------\n");
				System.out.println("🧩 1. O que é o TEA?");
				System.out.println("   O Transtorno do Espectro Autista é uma forma diferente de perceber,");
				System.out.println("   comunicar e vivenciar o mundo. Cada pessoa autista é única e pode");
				System.out.println("   ter diferentes necessidades e habilidades.\n");
				System.out.println("🔎 2. Sinais e características");
				System.out.println("   Comunicação; interação social; sensibilidade sensorial;");
				System.out.println("   interesses intensos; preferência por rotinas e previsibilidade.\n");
				System.out.println("📅 3. Por que a rotina ajuda?");
				System.out.println("   A previsibilidade traz segurança, ajuda a organizar o dia");
				System.out.println("   e pode reduzir a ansiedade diante de mudanças.\n");
				System.out.println("👪 4. Dicas para familiares e cuidadores");
				System.out.println("   Use linguagem clara; avise sobre mudanças; respeite o tempo da pessoa;");
				System.out.println("   celebre pequenas conquistas; ofereça pausas sensoriais.\n");
				System.out.println("💡 5. Mitos e verdades");
				System.out.println("   Mito: toda pessoa autista é igual.");
				System.out.println("   Verdade: o espectro é amplo e cada pessoa tem seu próprio jeito");
				System.out.println("   de ser, aprender e se comunicar.");
				System.out.println("---------------------------------------");


			} else if (opcao == 4) {
				
				System.out.println("\n---------- 👥 SOBRE NÓS ----------\n");
				System.out.println("🏢 Quem somos");
				System.out.println("   Somos uma empresa de tecnologia focada em ajudar pessoas com TEA");
				System.out.println("   nas suas rotinas.\n");
				System.out.println("🎯 Nossa missão");
				System.out.println("   Tornar o dia a dia mais previsível, acessível e acolhedor.\n");
				System.out.println("💙 Nossos valores");
				System.out.println("   Inclusão, acessibilidade, respeito e empatia.\n");
				System.out.println("🧩 Como o Teatopia ajuda");
				System.out.println("   Rotina visual, checklist de atividades e recursos de apoio");
				System.out.println("   a pessoas com o TEA.\n");
				System.out.println("🌐 Nossas redes");
				System.out.println("   📸 Instagram   💬 WhatsApp   💻 GitHub");
				System.out.println("----------------------------------");


			} else if (opcao != 0) {
				System.out.println("Opção inválida.");
			}


		} while (opcao != 0);


		System.out.println("Até logo!");
	}
}
