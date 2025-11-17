package com.tcs.training.sealeddemo;

sealed class Reader permits PDFReaders, Scanner,EXELReader  {
	
	
}


non-sealed class Scanner extends Reader {
	
}

final class PDFReaders extends Reader {
	
}

sealed class EXELReader extends Reader permits XLSReader,XLSXReader{
	
}

final class XLSReader extends EXELReader{
	
}
final class XLSXReader extends EXELReader{
	
}
class Z {
	
}
sealed abstract class A permits B,C {
	public abstract void display();
}

final class B extends A{

	@Override
	public void display() {
		// TODO Auto-generated method stub
		
	}

}
final class C extends A{

	@Override
	public void display() {
		// TODO Auto-generated method stub
		
	}

}
