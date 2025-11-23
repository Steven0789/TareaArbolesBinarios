public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        TAREA DE ÁRBOLES BINARIOS        ");
        System.out.println("=========================================\n");

        // -------------------------------------------------------------
        // TAREAS DE CREACIÓN
        // -------------------------------------------------------------
        
        // --- ÁRBOL A (Integer) ---
        System.out.println("--- 1. Creación del ÁRBOL A ---");
        BinarySearchTree<Integer> treeA = new BinarySearchTree<>();
        Integer[] clavesA = {10, 43, 24, -10, 54, 0, 23, 82, 43};
        for (Integer key : clavesA) {
            treeA.insert(key);
        }
        treeA.inorder(); // Muestra el árbol ordenado
        System.out.println("-----------------------------------------\n");

        // --- ÁRBOL B (Integer) ---
        System.out.println("--- 2. Creación del ÁRBOL B ---");
        BinarySearchTree<Integer> treeB = new BinarySearchTree<>();
        Integer[] clavesB = {32, 67, 43, 25, 52, 56, 78, 64, 23, 67};
        for (Integer key : clavesB) {
            treeB.insert(key);
        }
        treeB.inorder();
        System.out.println("-----------------------------------------\n");

        // --- ÁRBOL C (Character) ---
        System.out.println("--- 3. Creación del ÁRBOL C ---");
        BinarySearchTree<Character> treeC = new BinarySearchTree<>();
        Character[] clavesC = {'A', 'Y', 'E', 'F', 'G', 'X', 'W', 'U', 'Z', 'R', 'B'};
        for (Character key : clavesC) {
            treeC.insert(key);
        }
        treeC.inorder();
        System.out.println("-----------------------------------------\n");

        // -------------------------------------------------------------
        // TAREAS DE BÚSQUEDA (MOSTRANDO RECORRIDO)
        // -------------------------------------------------------------
        
        System.out.println("=========================================");
        System.out.println("           TAREAS DE BÚSQUEDA          ");
        System.out.println("=========================================\n");

        // --- Búsqueda en Árbol A ---
        System.out.println("--- 4. Búsqueda en Árbol A ---");
        treeA.search(22);
        treeA.search(0);
        treeA.search(24);
        treeA.search(23);
        System.out.println("-----------------------------------------\n");

        // --- Búsqueda en Árbol B ---
        System.out.println("--- 5. Búsqueda en Árbol B ---");
        treeB.search(23);
        treeB.search(24);
        treeB.search(25);
        System.out.println("-----------------------------------------\n");

        // --- Búsqueda en Árbol C ---
        System.out.println("--- 6. Búsqueda en Árbol C ---");
        treeC.search('U');
        treeC.search('V');
        treeC.search('W');
        System.out.println("-----------------------------------------\n");
        
        // -------------------------------------------------------------
        // TAREAS DE ADICIÓN (INSERCIÓN)
        // -------------------------------------------------------------
        
        System.out.println("=========================================");
        System.out.println("           TAREAS DE ADICIÓN           ");
        System.out.println("=========================================\n");
        
        // --- Adición a Árbol A ---
        System.out.println("--- 7. Adición a Árbol A: {-5, -3, 22, 44} ---");
        Integer[] addA = {-5, -3, 22, 44};
        for (Integer key : addA) {
            treeA.insert(key);
        }
        treeA.inorder();
        System.out.println("-----------------------------------------\n");
        
        // --- Adición a Árbol B ---
        System.out.println("--- 8. Adición a Árbol B: {24, 26, 27} ---");
        Integer[] addB = {24, 26, 27};
        for (Integer key : addB) {
            treeB.insert(key);
        }
        treeB.inorder();
        System.out.println("-----------------------------------------\n");
        
        // --- Adición a Árbol C ---
        System.out.println("--- 9. Adición a Árbol C: {L, M, N, O} ---");
        Character[] addC = {'L', 'M', 'N', 'O'};
        for (Character key : addC) {
            treeC.insert(key);
        }
        treeC.inorder();
        System.out.println("-----------------------------------------\n");
        
        // -------------------------------------------------------------
        // TAREAS DE ELIMINACIÓN
        // -------------------------------------------------------------
        
        System.out.println("=========================================");
        System.out.println("          TAREAS DE ELIMINACIÓN          ");
        System.out.println("=========================================\n");
        
        // --- Eliminación de Árbol A ---
        System.out.println("--- 10. Eliminación de Árbol A: {10, 54, 82} ---");
        treeA.delete(10); // Clave 10 (Raíz, 2 hijos): Reemplazada por su Sucesor Inorden (22).
        treeA.delete(54); // Clave 54 (1 hijo, ahora es 44): Reemplazada por 44.
        treeA.delete(82); // Clave 82 (0 hijos): Eliminada directamente.
        
        System.out.println("\nÁRBOL A FINAL:");
        treeA.inorder();
        System.out.println("-----------------------------------------\n");
    }
}