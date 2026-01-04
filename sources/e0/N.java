package E0;

import java.util.HashMap;
import java.util.List;

public final class N {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f827a = new HashMap();

    public void clear() {
        this.f827a.clear();
    }

    public <Model> void put(Class<Model> cls, List<K> list) {
        if (((M) this.f827a.put(cls, new M(list))) != null) {
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }
}
