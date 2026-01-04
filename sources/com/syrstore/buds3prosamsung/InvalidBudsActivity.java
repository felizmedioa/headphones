package com.syrstore.buds3prosamsung;

import A1.C0016a;
import A1.C0019d;
import L0.d;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.c;
import com.bumptech.glide.n;
import com.bumptech.glide.r;
import g.C0438l;

public class InvalidBudsActivity extends C0438l {
    private Button btnWhatsapp;
    private ImageView gifLoader;
    private TextView txtEstado;
    private TextView txtMotivo;
    private TextView txtResultado;

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        this.txtResultado.setVisibility(0);
        this.txtMotivo.setVisibility(0);
        this.btnWhatsapp.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("https://wa.me/51987508147?text=" + Uri.encode("Deseo comprar un producto de buena calidad con funciones reales")));
        startActivity(intent);
    }

    public void onBackPressed() {
        moveTaskToBack(true);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_invalid_buds);
        this.gifLoader = (ImageView) findViewById(R.id.gif_loader);
        this.txtEstado = (TextView) findViewById(R.id.txt_estado);
        this.txtResultado = (TextView) findViewById(R.id.txt_resultado);
        this.txtMotivo = (TextView) findViewById(R.id.txt_motivo);
        this.btnWhatsapp = (Button) findViewById(R.id.btn_whatsapp);
        r c3 = c.a(this).f4153f.c(this);
        c3.getClass();
        Context context = c3.f4297b;
        new n(c3.f4296a, c3, d.class, context).a(r.f4295m).y(Integer.valueOf(R.drawable.analizando_gif)).x(this.gifLoader);
        this.txtResultado.setVisibility(8);
        this.txtMotivo.setVisibility(8);
        this.btnWhatsapp.setVisibility(8);
        new Handler().postDelayed(new C0019d(8, this), 2000);
        this.btnWhatsapp.setOnClickListener(new C0016a(5, this));
    }
}
