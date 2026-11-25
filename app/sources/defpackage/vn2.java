package defpackage;

import androidx.datastore.core.CorruptionException;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vn2 implements ap6 {
    public Function1 b;

    public /* synthetic */ vn2(Function1 function1) {
        this.b = function1;
    }

    public rt60 a(Fragment fragment, dgh dghVar) {
        dghVar.getClass();
        return new rt60(fragment, this.b);
    }

    @Override // defpackage.ap6
    public Object c(CorruptionException corruptionException) {
        return this.b.invoke(corruptionException);
    }
}
