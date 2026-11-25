package defpackage;

import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cml {
    public TreeSet a;

    /* JADX WARN: Code duplicated, block: B:11:0x001a A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #0 {all -> 0x0018, blocks: (B:4:0x0003, B:6:0x0007, B:20:0x0033, B:22:0x0037, B:24:0x003d, B:11:0x001a, B:19:0x0031, B:18:0x002e, B:15:0x0028), top: B:29:0x0003, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0028 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final synchronized void a(boolean z) {
        dml dmlVar;
        TreeSet treeSetF;
        if (z) {
            dmlVar = dml.a;
            treeSetF = null;
            if (!qp6.a.contains(dml.class)) {
                treeSetF = dmlVar.f(this);
            }
            this.a = treeSetF;
        } else {
            try {
                TreeSet treeSet = this.a;
                if (treeSet == null || !Intrinsics.f(Boolean.valueOf(treeSet.isEmpty()), Boolean.FALSE)) {
                    dmlVar = dml.a;
                    treeSetF = null;
                    if (!qp6.a.contains(dml.class)) {
                        try {
                            treeSetF = dmlVar.f(this);
                        } catch (Throwable th) {
                            qp6.a(dml.class, th);
                        }
                    }
                    this.a = treeSetF;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        TreeSet treeSet2 = this.a;
        if (treeSet2 == null || treeSet2.isEmpty()) {
            e();
        }
    }

    public String b() {
        return "com.instagram.platform.AppAuthorizeActivity";
    }

    public String c() {
        return "com.instagram.android";
    }

    public String d() {
        return "id_token,token,signed_request,graph_domain";
    }

    public void e() {
    }
}
