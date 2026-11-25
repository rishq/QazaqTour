package defpackage;

import androidx.datastore.preferences.protobuf.e;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m0r extends e {
    private static final m0r DEFAULT_INSTANCE;
    private static volatile fpp PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private bwg strings_ = vnr.k();

    static {
        m0r m0rVar = new m0r();
        DEFAULT_INSTANCE = m0rVar;
        e.i(m0r.class, m0rVar);
    }

    public static m0r n() {
        return DEFAULT_INSTANCE;
    }

    public static l0r p() {
        return (l0r) ((nhe) DEFAULT_INSTANCE.b(xhe.NEW_BUILDER));
    }

    @Override // androidx.datastore.preferences.protobuf.e
    public final Object b(xhe xheVar) {
        fpp qheVar;
        switch (h0r.a[xheVar.ordinal()]) {
            case 1:
                return new m0r();
            case 2:
                return new l0r();
            case 3:
                return new izr(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                fpp fppVar = PARSER;
                if (fppVar != null) {
                    return fppVar;
                }
                synchronized (m0r.class) {
                    try {
                        qheVar = PARSER;
                        if (qheVar == null) {
                            qheVar = new qhe();
                            PARSER = qheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return qheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(Iterable iterable) {
        i5 i5Var = (i5) this.strings_;
        if (!i5Var.f()) {
            vnr vnrVar = (vnr) i5Var;
            int size = vnrVar.size();
            this.strings_ = vnrVar.n(size == 0 ? 10 : size * 2);
        }
        List list = this.strings_;
        Charset charset = fwg.a;
        if (iterable instanceof d2i) {
            List listE = ((d2i) iterable).e();
            fbu.u(list);
            list.size();
            Iterator it = listE.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof yr3) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                yr3.k(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof h5r) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size2 = list.size();
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                    list.remove(size3);
                }
                k530.j(str);
                return;
            }
            list.add(obj);
        }
    }

    public final bwg o() {
        return this.strings_;
    }
}
