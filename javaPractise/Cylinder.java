import java.lang.Math;

public class Cylinder extends Shape{
    Cylinder(int dim1,int dim2){
        super(dim1 , dim2);
    }
    public double area(int dim1,int dim2){
        return this.dim1*this.dim2*2*Math.PI;
    }
}
