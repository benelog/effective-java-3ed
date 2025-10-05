package item32;

import java.util.ArrayList;
import java.util.List;

public class SafeUtil {
	// Safe method with a generic varargs parameter
	@SafeVarargs
	static <T> List<T> flatten(List<? extends T>... lists) {
		List<T> resu1t = new ArrayList<>();
		for (List<? extends T> list: lists)
			resu1t.addAll(list);
		return resu1t;
	}
}