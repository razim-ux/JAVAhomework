package demo;

public class BinaryTree {
   
        // Вложенный класс для узла
        private static class Node {
            Object value;
            Node left;
            Node right;

            public Node(Object value) {
                this.value = value;
                this.left = null;
                this.right = null;
            }
        }

        private Node root;

        public BinaryTree() {
            this.root = null;
        }

        // Метод для добавления элемента
        public void add(Object value) {
            root = addRecursive(root, value);
        }

        // Рекурсивная helper-метод для добавления
        private Node addRecursive(Node current, Object value) {
            if (current == null) {
                // Если текущий узел null, создаём новый
                return new Node(value);
            }

            // В этой простой реализации заполняем дерево послойно, слева направо
            if (current.left == null) {
                current.left = addRecursive(current.left, value);
            } else if (current.right == null) {
                current.right = addRecursive(current.right, value);
            } else {
                // Если оба поддерева не пусты, идём в левое
                current.left = addRecursive(current.left, value);
            }

            return current;
        }

        // Проверка, пустое ли дерево
        public boolean isEmpty() {
            return root == null;
        }

        // Пример обхода (симметричный: левый-корень-правый)
        public void inorderTraversal() {
            inorderTraversal(root);
        }

        private void inorderTraversal(Node node) {
            if (node != null) {
                inorderTraversal(node.left);
                System.out.print(" " + node.value);
                inorderTraversal(node.right);
            }
        }

        // Пример использования
        public static void main(String args) {
            BinaryTree tree = new BinaryTree();
            tree.add(1);
            tree.add(2);
            tree.add(3);
            tree.add(4);
            tree.add(5);

            System.out.println("Симметричный обход:");
            tree.inorderTraversal(); // Вывод: 1 2 4 5 3
        }
    }


