package com.kreative.bitsnpicas.puaa;

import java.util.Arrays;

public class UnihanVariantsCodec extends AbstractUnihanCodec {
	public UnihanVariantsCodec() {
		super(
			"Unihan_Variants.txt",
			Arrays.asList(
				"kJapaneseNewVariant",         // added in Unicode 18.0
				"kJapaneseOldVariant",         // added in Unicode 18.0
				"kSemanticVariant",            //
				"kSimplifiedVariant",          //
				"kSpecializedSemanticVariant", //
				"kSpoofingVariant",            // added in Unicode 13.0
				"kTraditionalVariant",         //
				"kZVariant"                    //
			)
		);
	}
}
