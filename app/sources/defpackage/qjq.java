package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class qjq implements emv, wu3 {
    public final String a;
    public final zhe b;
    public final int c;
    public int d;
    public final String[] e;
    public final List[] f;
    public ArrayList g;
    public final boolean[] h;
    public Map i;
    public final xvh j;
    public final xvh k;
    public final xvh l;

    public qjq(String str, zhe zheVar, int i) {
        str.getClass();
        this.a = str;
        this.b = zheVar;
        this.c = i;
        this.d = -1;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.h = new boolean[i3];
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.i = aaaVar;
        f2i f2iVar = f2i.PUBLICATION;
        this.j = myh.a(f2iVar, new Function0(this) { // from class: pjq
            public final /* synthetic */ qjq c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                egh[] eghVarArrChildSerializers;
                ArrayList arrayList;
                egh[] eghVarArrTypeParametersSerializers;
                byte b2 = b;
                qjq qjqVar = this.c;
                switch (b2) {
                    case 0:
                        zhe zheVar2 = qjqVar.b;
                        return (zheVar2 == null || (eghVarArrChildSerializers = zheVar2.childSerializers()) == null) ? isg.f : eghVarArrChildSerializers;
                    case 1:
                        zhe zheVar3 = qjqVar.b;
                        if (zheVar3 == null || (eghVarArrTypeParametersSerializers = zheVar3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(eghVarArrTypeParametersSerializers.length);
                            for (egh eghVar : eghVarArrTypeParametersSerializers) {
                                arrayList.add(eghVar.getDescriptor());
                            }
                        }
                        return yg8.q(arrayList);
                    default:
                        return Integer.valueOf(bb20.W(qjqVar, (emv[]) qjqVar.k.getValue()));
                }
            }
        });
        final byte b2 = 1;
        this.k = myh.a(f2iVar, new Function0(this) { // from class: pjq
            public final /* synthetic */ qjq c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                egh[] eghVarArrChildSerializers;
                ArrayList arrayList;
                egh[] eghVarArrTypeParametersSerializers;
                byte b3 = b2;
                qjq qjqVar = this.c;
                switch (b3) {
                    case 0:
                        zhe zheVar2 = qjqVar.b;
                        return (zheVar2 == null || (eghVarArrChildSerializers = zheVar2.childSerializers()) == null) ? isg.f : eghVarArrChildSerializers;
                    case 1:
                        zhe zheVar3 = qjqVar.b;
                        if (zheVar3 == null || (eghVarArrTypeParametersSerializers = zheVar3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(eghVarArrTypeParametersSerializers.length);
                            for (egh eghVar : eghVarArrTypeParametersSerializers) {
                                arrayList.add(eghVar.getDescriptor());
                            }
                        }
                        return yg8.q(arrayList);
                    default:
                        return Integer.valueOf(bb20.W(qjqVar, (emv[]) qjqVar.k.getValue()));
                }
            }
        });
        final byte b3 = 2;
        this.l = myh.a(f2iVar, new Function0(this) { // from class: pjq
            public final /* synthetic */ qjq c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                egh[] eghVarArrChildSerializers;
                ArrayList arrayList;
                egh[] eghVarArrTypeParametersSerializers;
                byte b4 = b3;
                qjq qjqVar = this.c;
                switch (b4) {
                    case 0:
                        zhe zheVar2 = qjqVar.b;
                        return (zheVar2 == null || (eghVarArrChildSerializers = zheVar2.childSerializers()) == null) ? isg.f : eghVarArrChildSerializers;
                    case 1:
                        zhe zheVar3 = qjqVar.b;
                        if (zheVar3 == null || (eghVarArrTypeParametersSerializers = zheVar3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(eghVarArrTypeParametersSerializers.length);
                            for (egh eghVar : eghVarArrTypeParametersSerializers) {
                                arrayList.add(eghVar.getDescriptor());
                            }
                        }
                        return yg8.q(arrayList);
                    default:
                        return Integer.valueOf(bb20.W(qjqVar, (emv[]) qjqVar.k.getValue()));
                }
            }
        });
    }

    @Override // defpackage.wu3
    public final Set a() {
        return this.i.keySet();
    }

    @Override // defpackage.emv
    public al6 b() {
        return aex.u;
    }

    @Override // defpackage.emv
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.emv
    public final int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qjq) {
            emv emvVar = (emv) obj;
            if (Intrinsics.f(this.a, emvVar.i()) && Arrays.equals((emv[]) this.k.getValue(), (emv[]) ((qjq) obj).k.getValue())) {
                int iE = emvVar.e();
                int i = this.c;
                if (i == iE) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (Intrinsics.f(h(i2).i(), emvVar.h(i2).i()) && Intrinsics.f(h(i2).b(), emvVar.h(i2).b())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.emv
    public final String f(int i) {
        return this.e[i];
    }

    @Override // defpackage.emv
    public final List g(int i) {
        List list = this.f[i];
        return list == null ? y9a.b : list;
    }

    @Override // defpackage.emv
    public final List getAnnotations() {
        ArrayList arrayList = this.g;
        return arrayList == null ? y9a.b : arrayList;
    }

    @Override // defpackage.emv
    public emv h(int i) {
        return ((egh[]) this.j.getValue())[i].getDescriptor();
    }

    public int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // defpackage.emv
    public final String i() {
        return this.a;
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        return this.h[i];
    }

    public final void k(String str, boolean z) {
        str.getClass();
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.h[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.i = map;
        }
    }

    public final void l(Annotation annotation) {
        annotation.getClass();
        ArrayList arrayList = this.g;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.g = arrayList;
        }
        arrayList.add(annotation);
    }

    public String toString() {
        return bb20.L0(this);
    }
}
