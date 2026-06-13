class Node:
    def __init__(self, data):
        self.data = data
        self.left = None
        self.right = None


class BST:

    def buildBST(self, root, ele):
        if root is None:
            return Node(ele)

        if ele < root.data:
            root.left = self.buildBST(root.left, ele)
        else:
            root.right = self.buildBST(root.right, ele)

        return root

    def inorder(self, root):
        if root is None:
            return

        self.inorder(root.left)
        print(root.data, end=" ")
        self.inorder(root.right)

    def search_recursively(self, key, node):
        if node is None or node.data == key:
            return node

        if key < node.data:
            return self.search_recursively(key, node.left)

        return self.search_recursively(key, node.right)


root = None
b = BST()

for ele in [10, 5, 25, 2, 7, 30]:
    root = b.buildBST(root, ele)

print("Inorder Traversal:")
b.inorder(root)

result = b.search_recursively(7, root)

if result:
    print("\nElement Found:", result.data)
else:
    print("\nElement Not Found")


root = None
b = BST()

for ele in [10, 5, 25, 2, 7, 30]:
    root = b.buildBST(root, ele)

b.inorder(root)

b.search_recursively(7, root)