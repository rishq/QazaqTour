package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.qazaqtour.denali.view.DenaliLinkPrimaryMedium;
import com.qazaqtour.denali.view.DenaliLinkPrimarySmall;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kyd extends ek20 {
    public static final /* synthetic */ int z = 0;
    public final DenaliLinkPrimarySmall s;
    public final RecyclerView t;
    public final DenaliButtonPrimaryMedium u;
    public final TextView v;
    public final DenaliLinkPrimaryMedium w;
    public final a1z x;
    public zdk y;

    public kyd(y68 y68Var, View view, DenaliLinkPrimarySmall denaliLinkPrimarySmall, RecyclerView recyclerView, DenaliButtonPrimaryMedium denaliButtonPrimaryMedium, TextView textView, DenaliLinkPrimaryMedium denaliLinkPrimaryMedium, a1z a1zVar) {
        super(y68Var, view, 2);
        this.s = denaliLinkPrimarySmall;
        this.t = recyclerView;
        this.u = denaliButtonPrimaryMedium;
        this.v = textView;
        this.w = denaliLinkPrimaryMedium;
        this.x = a1zVar;
    }
}
