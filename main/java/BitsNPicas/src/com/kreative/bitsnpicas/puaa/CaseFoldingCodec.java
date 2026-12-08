package com.kreative.bitsnpicas.puaa;

import java.io.PrintWriter;
import java.util.Scanner;
import com.kreative.bitsnpicas.truetype.PuaaSubtable;
import com.kreative.bitsnpicas.truetype.PuaaSubtableEntry;
import com.kreative.bitsnpicas.truetype.PuaaTable;

public class CaseFoldingCodec extends PuaaCodec {
	@Override
	public String getFileName() {
		return "CaseFolding.txt";
	}
	
	@Override
	public String[] getPropertyNames() {
		return new String[]{
			"Case_Folding",
		};
	}
	
	@Override
	public void compile(PuaaTable puaa, Scanner in) {
		PuaaSubtable caseFolding = puaa.getOrCreateSubtable("Case_Folding");
		while (in.hasNextLine()) {
			String[] fields = PuaaUtility.splitLine(in.nextLine());
			if (fields == null || fields.length < 3) continue;
			try {
				int[] r = PuaaUtility.splitRange(fields[0]);
				String status = fields[1].trim();
				String[] words = fields[2].trim().split("\\s+");
				int[] values = new int[words.length];
				for (int i = 0; i < words.length; i++) {
					values[i] = Integer.parseInt(words[i], 16);
				}
				PuaaSubtableEntry.CaseMapping e = new PuaaSubtableEntry.CaseMapping();
				e.firstCodePoint = r[0];
				e.lastCodePoint = r[1];
				e.condition = status;
				e.values = values;
				caseFolding.add(e);
			} catch (NumberFormatException nfe) {}
		}
	}
	
	@Override
	public void decompile(PuaaTable puaa, PrintWriter out) {
		PuaaSubtable caseFolding = puaa.getSubtable("Case_Folding");
		if (caseFolding == null || caseFolding.isEmpty()) return;
		for (PuaaSubtableEntry e : caseFolding) {
			String r = PuaaUtility.joinRange(e);
			String v = e.getPropertyValue(e.firstCodePoint);
			int o = v.indexOf(";");
			String status = (o < 0) ? "C" : v.substring(o + 1).trim();
			String value = ((o < 0) ? v : v.substring(0, o)).trim();
			out.println(r + "; " + status + "; " + value + ";");
		}
	}
}
