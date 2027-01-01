public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String[][] taulell = new String[4][4];
    for(String[] fila:taulell){
        Arrays.fill(fila,"*");
    }
    System.out.println("Digues unes coordenades (format A1, D3, per exemple. Sent lletra=fila, num=columna)");
    System.out.print("  1 2 3 4");
    for(int fila = 0;fila<taulell.length;fila++){
        System.out.println("");
        char lletra = (char)('A'+fila);
        System.out.print(lletra+" ");
        for(int col = 0;col<taulell[fila].length;col++){
            System.out.print(taulell[fila][col]+" ");
        }
    }
    System.out.println();
    int coord1rand = (int) (Math.random()*taulell.length);
    int coord2rand = (int) (Math.random()*taulell[0].length);
    String coordUserl = sc.nextLine();
    String coordUser = coordUserl.toUpperCase();
    char coord1 = coordUser.charAt(0);
    char coord2 = coordUser.charAt(1);
    int pos1 = coord1 - 'A';
    int pos2 = (int) coord2-'1';//fem -'1' ja que en asci 1==49, per tant A1 == A49, i si restem queda A0.
    int counter = 1;
    while(coord1rand!=pos1||coord2rand!=pos2){
        System.out.println(coordUser+" = AIGUA");
        System.out.println("Digues unes coordenades (format A1, D3, per exemple. Sent lletra=fila, num=columna)");
        System.out.print("  1 2 3 4");
        for(int fila = 0;fila<taulell.length;fila++){
            System.out.println("");
            char lletra = (char)('A'+fila);
            System.out.print(lletra+" ");
            for(int col = 0;col<taulell[fila].length;col++){
                System.out.print(taulell[fila][col]+" ");
            }
        }
        System.out.println();
        counter++;
        coordUserl = sc.nextLine();
        coordUser = coordUserl.toUpperCase();
        coord1 = coordUser.charAt(0);
        coord2 = coordUser.charAt(1);
        pos1 = coord1 - 'A';
        pos2 = (int) coord2-'1';
    }
    System.out.println(coordUser+" = Tocat i enfonsat. Enhorabona, has enfonsat el vaixell en "+counter+" intents!!!");
    System.out.println("Improvements branch");
    System.out.print("  1 2 3 4");
    for(int fila = 0;fila<taulell.length;fila++){
        System.out.println("");
        char lletra = (char)('A'+fila);
        System.out.print(lletra+" ");
        for(int col = 0;col<taulell[fila].length;col++){
            if(fila==pos1&&col==pos2){
                System.out.print("V ");
            }else{
                System.out.print(taulell[fila][col]+" ");
            }
        }
    }
}