package n;

import android.view.View;
import android.widget.AdapterView;
import n.T;

public final class U implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ T.b f6053a;

    public U(T.b bVar) {
        this.f6053a = bVar;
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        T.b bVar = this.f6053a;
        T.this.setSelection(i2);
        if (T.this.getOnItemClickListener() != null) {
            T.this.performItemClick(view, i2, bVar.f6049K.getItemId(i2));
        }
        bVar.dismiss();
    }
}
