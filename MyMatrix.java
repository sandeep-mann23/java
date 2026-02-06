class Matrix{
    int rows,cols,elem[][];
    Matrix(int r,int c){rows=r;cols=c;
    elem=new int[rows][cols];
    }
    Matrix(int r,int c,int[][] e)
    {
        rows=r;cols=c;
        elem = new int[rows][cols];
        for(int i=0;i<rows;i++)
        for(int j=0;j<cols;j++)
            elem[i][j]=e[i][j];
    }
    void sum(Matrix m1,Matrix m2){        
        for(int i=0;i<rows;i++)
            for(int j=0;j<cols;j++)
                this.elem[i][j]=m1.elem[i][j]+m2.elem[i][j];       
    }
    void display(){
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++)
                System.out.print(elem[i][j]+"\t");
            System.out.println();
        }
    }
}
public class MyMatrix{
    public static void main(String[] s){
        int elem1[][]={{Integer.parseInt(s[0]),Integer.parseInt(s[1])},{Integer.parseInt(s[2]),Integer.parseInt(s[3])}};
        int elem2[][]={{Integer.parseInt(s[4]),Integer.parseInt(s[5])},{Integer.parseInt(s[6]),Integer.parseInt(s[7])}};
        Matrix matrix1=new Matrix(2,2,elem1);
        Matrix matrix2=new Matrix(2,2,elem2);
        Matrix Sum=new Matrix(2,2);
        Sum.sum(matrix1,matrix2);                
        Sum.display();
    }
}