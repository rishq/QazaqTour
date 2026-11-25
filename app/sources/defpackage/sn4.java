package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sn4 extends m1 {
    public final x9l d;
    public final List e;
    public final Collection f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn4(x9l x9lVar, List list, Collection collection, fcj fcjVar) {
        super(fcjVar);
        if (list == null) {
            i(1);
            throw null;
        }
        if (collection == null) {
            i(2);
            throw null;
        }
        if (fcjVar == null) {
            i(3);
            throw null;
        }
        this.d = x9lVar;
        this.e = Collections.unmodifiableList(new ArrayList(list));
        this.f = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void i(int i) {
        String str = (i == 4 || i == 5 || i == 6 || i == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6 || i == 7) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i == 4) {
            objArr[1] = "getParameters";
        } else if (i == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i != 4 && i != 5 && i != 6 && i != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6 && i != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.y210
    public final boolean E() {
        return true;
    }

    @Override // defpackage.h6
    public final Collection a() {
        Collection collection = this.f;
        if (collection != null) {
            return collection;
        }
        i(6);
        throw null;
    }

    @Override // defpackage.y210
    public final List getParameters() {
        List list = this.e;
        if (list != null) {
            return list;
        }
        i(4);
        throw null;
    }

    @Override // defpackage.y210
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final x9l C() {
        x9l x9lVar = this.d;
        if (x9lVar != null) {
            return x9lVar;
        }
        i(5);
        throw null;
    }

    public final String toString() {
        return w69.f(this.d).a;
    }
}
