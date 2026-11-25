package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mu50 {
    public static final Pattern b = Pattern.compile("^[a-zA-Z0-9 ]+$");
    public final ArrayList a = new ArrayList();

    public final void a(View view, cu50 cu50Var) {
        lu50 lu50Var;
        if (view == null) {
            k530.l("FriendlyObstruction is null");
            return;
        }
        if (!b.matcher("Ad overlay").matches()) {
            k530.l("FriendlyObstruction has detailed reason that contains characters not in [a-z][A-Z][0-9] or space");
            return;
        }
        ArrayList arrayList = this.a;
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                lu50Var = null;
                break;
            }
            lu50Var = (lu50) it.next();
        } while (lu50Var.a.get() != view);
        if (lu50Var == null) {
            arrayList.add(new lu50(view, cu50Var));
        }
    }
}
