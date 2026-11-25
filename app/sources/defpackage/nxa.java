package defpackage;

import com.google.firebase.abt.component.AbtRegistrar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nxa implements sg5 {
    public static final nxa b = new nxa();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(int i, String str) {
        throw new IllegalArgumentException(str + ((char) i));
    }

    public static /* synthetic */ void c(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4 + obj5).toString());
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        return AbtRegistrar.lambda$getComponents$0(lxcVar);
    }
}
