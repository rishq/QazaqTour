package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.contentlist.listmapview.ListMapViewComposeFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uvv {
    public final o38 a;
    public final ene b;

    public uvv(o38 o38Var, ene eneVar) {
        eneVar.getClass();
        this.a = o38Var;
        this.b = eneVar;
    }

    public static void a(q qVar, dki dkiVar, View view) {
        y supportFragmentManager = qVar.getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.d("ListMapViewComposeFragment");
        int id = view.getId();
        ListMapViewComposeFragment listMapViewComposeFragment = new ListMapViewComposeFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("ListMapViewComposeFragment.LoadConfig", dkiVar);
        int i = uad.t;
        bundle.putParcelable("FlexMap.padding", null);
        listMapViewComposeFragment.setArguments(bundle);
        aVar.n(id, listMapViewComposeFragment, null);
        aVar.g();
    }
}
