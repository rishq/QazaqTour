package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vjc extends ek20 {
    public static final /* synthetic */ int w = 0;
    public final RecyclerView s;
    public final TextView t;
    public final DenaliButtonFlatMedium u;
    public String v;

    public vjc(y68 y68Var, View view, RecyclerView recyclerView, TextView textView, DenaliButtonFlatMedium denaliButtonFlatMedium) {
        super(y68Var, view, 0);
        this.s = recyclerView;
        this.t = textView;
        this.u = denaliButtonFlatMedium;
    }
}
