package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class lc00 {
    public static final ggz a(h30 h30Var) {
        Object next;
        String type = h30Var.getType();
        if (type == null) {
            k530.f("trail page Attribute type is a required field");
            return null;
        }
        String strY = StringsKt.Y("trail-", type);
        yra yraVar = kc00.a;
        yraVar.getClass();
        s3 s3Var = new s3(yraVar, (byte) 0);
        do {
            if (!s3Var.hasNext()) {
                next = null;
                break;
            }
            next = s3Var.next();
        } while (!Intrinsics.f(((ggz.b) next).getDbValue(), strY));
        ggz.b bVar = (ggz.b) next;
        String uid = h30Var.getUid();
        if (uid == null) {
            k530.f("trail page Attribute uid is a required field");
            return null;
        }
        String name = h30Var.getName();
        if (name == null) {
            k530.f("trail page Attribute name is a required field");
            return null;
        }
        ggz ggzVar = new ggz(bVar, uid, name);
        Integer bitfieldPosition = h30Var.getBitfieldPosition();
        if (bitfieldPosition != null) {
            ggzVar.setSortOrder(bitfieldPosition.intValue());
        }
        return ggzVar;
    }

    public static final ggz b(i30 i30Var) {
        Object next;
        i30Var.getClass();
        String type = i30Var.getType();
        if (type == null) {
            k530.f("trail page Attribute type is a required field");
            return null;
        }
        String strY = StringsKt.Y("trail-", type);
        yra yraVar = kc00.a;
        yraVar.getClass();
        s3 s3Var = new s3(yraVar, (byte) 0);
        do {
            if (!s3Var.hasNext()) {
                next = null;
                break;
            }
            next = s3Var.next();
        } while (!Intrinsics.f(((ggz.b) next).getDbValue(), strY));
        ggz.b bVar = (ggz.b) next;
        String uid = i30Var.getUid();
        if (uid == null) {
            k530.f("trail page Attribute uid is a required field");
            return null;
        }
        String name = i30Var.getName();
        if (name == null) {
            k530.f("trail page Attribute name is a required field");
            return null;
        }
        ggz ggzVar = new ggz(bVar, uid, name);
        Integer bitfieldPosition = i30Var.getBitfieldPosition();
        if (bitfieldPosition != null) {
            ggzVar.setSortOrder(bitfieldPosition.intValue());
        }
        return ggzVar;
    }

    public static final ggz c(j30 j30Var) {
        Object next;
        String type = j30Var.getType();
        if (type == null) {
            k530.f("trail page Attribute type is a required field");
            return null;
        }
        String strY = StringsKt.Y("trail-", type);
        yra yraVar = kc00.a;
        yraVar.getClass();
        s3 s3Var = new s3(yraVar, (byte) 0);
        do {
            if (!s3Var.hasNext()) {
                next = null;
                break;
            }
            next = s3Var.next();
        } while (!Intrinsics.f(((ggz.b) next).getDbValue(), strY));
        ggz.b bVar = (ggz.b) next;
        String uid = j30Var.getUid();
        if (uid == null) {
            k530.f("trail page Attribute uid is a required field");
            return null;
        }
        String name = j30Var.getName();
        if (name == null) {
            k530.f("trail page Attribute name is a required field");
            return null;
        }
        ggz ggzVar = new ggz(bVar, uid, name);
        Integer bitfieldPosition = j30Var.getBitfieldPosition();
        if (bitfieldPosition != null) {
            ggzVar.setSortOrder(bitfieldPosition.intValue());
        }
        return ggzVar;
    }

    public static final ggz d(k30 k30Var) {
        Object next;
        k30Var.getClass();
        String type = k30Var.getType();
        if (type == null) {
            k530.f("trail page Attribute type is a required field");
            return null;
        }
        String strY = StringsKt.Y("trail-", type);
        yra yraVar = kc00.a;
        yraVar.getClass();
        s3 s3Var = new s3(yraVar, (byte) 0);
        do {
            if (!s3Var.hasNext()) {
                next = null;
                break;
            }
            next = s3Var.next();
        } while (!Intrinsics.f(((ggz.b) next).getDbValue(), strY));
        ggz.b bVar = (ggz.b) next;
        String uid = k30Var.getUid();
        if (uid == null) {
            k530.f("trail page Attribute uid is a required field");
            return null;
        }
        String name = k30Var.getName();
        if (name == null) {
            k530.f("trail page Attribute name is a required field");
            return null;
        }
        ggz ggzVar = new ggz(bVar, uid, name);
        Integer bitfieldPosition = k30Var.getBitfieldPosition();
        if (bitfieldPosition != null) {
            ggzVar.setSortOrder(bitfieldPosition.intValue());
        }
        return ggzVar;
    }

    public static final ArrayList e(List list, tfj tfjVar) {
        Object fctVar;
        tfj tfjVar2;
        byte b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m30 m30Var = (m30) it.next();
            try {
                ect ectVar = gct.c;
                if (m30Var == null) {
                    b = -1;
                } else if (m30Var instanceof h30) {
                    b = 0;
                } else if (m30Var instanceof i30) {
                    b = 1;
                } else if (m30Var instanceof j30) {
                    b = 2;
                } else if (m30Var instanceof k30) {
                    b = 3;
                } else {
                    b = m30Var instanceof l30 ? (byte) 4 : (byte) -2;
                }
                if (b == 0) {
                    fctVar = a((h30) m30Var);
                } else if (b == 1) {
                    fctVar = b((i30) m30Var);
                } else if (b == 2) {
                    fctVar = c((j30) m30Var);
                } else {
                    if (b != 3) {
                        if (b != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new IllegalStateException("Untyped attribute not supported");
                    }
                    fctVar = d((k30) m30Var);
                }
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB == null) {
                tfjVar2 = tfjVar;
            } else {
                tfjVar2 = tfjVar;
                tfj.k(tfjVar2, "TrailPageApiToLegacyDomainModelTransformers", u.j("Failed to convert attribute: ", m30Var.getUid(), ", ", m30Var.getType()), thB, null, null, 24);
                fctVar = null;
            }
            ggz ggzVar = (ggz) fctVar;
            if (ggzVar != null) {
                arrayList.add(ggzVar);
            }
            tfjVar = tfjVar2;
        }
        return arrayList;
    }
}
