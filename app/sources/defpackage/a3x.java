package defpackage;

import android.net.Uri;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.StartActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a3x extends yk6 {
    public Uri h;
    public String i;
    public Object j;
    public hk8 k;
    public StartActivity l;
    public StartActivity m;
    public /* synthetic */ Object n;
    public final /* synthetic */ StartActivity o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3x(StartActivity startActivity, yk6 yk6Var) {
        super(yk6Var);
        this.o = startActivity;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        int i = StartActivity.K1;
        return this.o.L(this);
    }
}
