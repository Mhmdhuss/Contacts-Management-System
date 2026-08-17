package model;

import java.io.Serializable;

public class PhoneNumber implements Serializable{
	private String numero;
	private String regionCode;

	public PhoneNumber(String r, String n) {
		numero = n;
		regionCode = r;
	}

	public String getNumero() {
		return numero + "";
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getRegionCode() {
		return regionCode + "";
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public String toString() {
		return  regionCode + " " + numero;
	}
}
