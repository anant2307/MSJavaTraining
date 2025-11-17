package com.tcs.training;

public enum Currency {
	RUPEE("USD") {
		@Override
		public String getSYmbol() {
			return "₹";
		}

		@Override
		public double toINR(double ammount) {
			return 87.23 * ammount;
		}
	},
	DOLLAR("RS"){
		@Override
		public String getSYmbol() {
			return "$";
		}

		@Override
		public double toINR(double ammount) {
			return 0.87 * ammount;
		}
	};

	String origin;
	public abstract double toINR(double ammount);
	public abstract String getSYmbol();
	private Currency(String origin) {
		this.origin = origin;
	}

	public String getOrigin() {
		return origin;
	}
	

}
