package defpackage;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l37 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ l37(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                z37 z37Var = (z37) obj;
                if (z37Var != null) {
                    Toast.makeText(context, z37Var.a, 0).show();
                    return Unit.a;
                }
                k530.a();
                return null;
            case 1:
                a7b a7bVar = (a7b) obj;
                if (a7bVar != null) {
                    Toast.makeText(context, a7bVar.a, 0).show();
                    return Unit.a;
                }
                k530.a();
                return null;
            case 2:
                qtd qtdVar = (qtd) obj;
                if (qtdVar != null) {
                    Toast.makeText(context, qtdVar.a, 0).show();
                    return Unit.a;
                }
                k530.a();
                return null;
            case 3:
                dqh dqhVar = (dqh) obj;
                if (dqhVar == null) {
                    k530.a();
                    return null;
                }
                j3h j3hVar = dqhVar.b;
                Uri uri = dqhVar.a;
                hi6 hi6Var = dqhVar.c;
                hi6Var.getClass();
                context.getClass();
                ((m3w) j3hVar.c).f(uri, hi6Var, context, null);
                return Unit.a;
            case 4:
                kyn kynVar = (kyn) obj;
                if (kynVar != null) {
                    if (kynVar instanceof jyn) {
                        Toast.makeText(context, ((jyn) kynVar).a, 0).show();
                    } else if (kynVar instanceof iyn) {
                        new rx(context).setTitle("Delete All Observations").c("Are you sure you want to delete all observations? This action cannot be undone.").setPositiveButton(R.string.delete, new ow6(kynVar, (byte) 2)).setNegativeButton(R.string.cancel, new n00((byte) 2)).j();
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                if (((y810) obj) != null) {
                    Toast.makeText(context, "Welcome to park views cleared.", 0).show();
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }
}
