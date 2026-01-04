package G1;

import Q1.l;
import java.util.Collection;

public class m extends l {
    public static int a(Collection collection) {
        l.checkNotNullParameter(collection, "<this>");
        if (collection instanceof Collection) {
            return collection.size();
        }
        return 10;
    }
}
