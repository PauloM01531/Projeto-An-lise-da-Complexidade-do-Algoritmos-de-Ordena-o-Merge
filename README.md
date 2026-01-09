O projeto consiste em implementar um software para leitura de 15 conjuntos de arquivos contendo números inteiros não repetido e desordenados.
O primeiro arquivo deverá conter 10 mil números, o segundo 20 mil, até o último contendo 150mil números.
Cada arquivo é lido, armazenado os seus valores em um vetor para que em seguida possa ser ordenado de duas formas diferentes. Serão utilizados dois algoritmos de ordenação atribuídos, sendo um deles de complexidade O(n²) e outro O(n.log n). 

Pelo fato dos Sistemas Operacionais que utilizamos serem multitarefas, e não possuirmos nenhuma forma de isolar as outras rotinas realizadas pelo Sistema Operacional de forma que o processamento se destine apenas a execução do nosso software, a ação de captura de tempo de apenas uma execução do algoritmo de ordenação poderá facilmente destoar da realidade, pois em determinados momentos, o Sistema Operacional poderá estar realizando uma rotina paralela de forma que o desempenho venha a ser comprometido.
Desta forma, para contornarmos esta situação,  o processo de ordenação e captura de tempo deverá ser realizado pelo menos 30 vezes e então utilizaremos a média destes valores como referência de tempo de processamento de cada algoritmos.

Com os tempos de execução de cada algoritmo para cada arquivo, deverão ser gerados os gráficos com o tempo médio da execução de cada arquivo a fim de observar o comportamento em relação ao crescimento conforme a função de complexidade a qual o algoritmo pertence. 

