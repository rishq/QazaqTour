package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class eos implements dos {
    public final beh b;
    public final mos c;

    public eos(beh behVar) {
        behVar.getClass();
        this.b = behVar;
        this.c = oo3.N(null, new pbs(0, this, fos.class, "computeAbsentArguments", "computeAbsentArguments(Lkotlin/reflect/jvm/internal/ReflectKCallable;)[Ljava/lang/Object;", 1, (byte) 8));
    }

    public final beh C() {
        return this.b;
    }

    @Override // defpackage.dos
    public List a() {
        return getParameters();
    }

    @Override // defpackage.aeh
    public final Object call(Object... objArr) throws IllegalCallableAccessException {
        objArr.getClass();
        try {
            return v().call(objArr);
        } catch (IllegalAccessException e) {
            throw new IllegalCallableAccessException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00d0  */
    @Override // defpackage.aeh
    public final Object callBy(Map map) throws IllegalCallableAccessException {
        int i;
        Object objU;
        map.getClass();
        boolean z = false;
        if (fos.F(this)) {
            List<vfh> parameters = getParameters();
            ArrayList arrayList = new ArrayList(jz4.q(10, parameters));
            for (vfh vfhVar : parameters) {
                if (map.containsKey(vfhVar)) {
                    objU = map.get(vfhVar);
                    if (objU == null) {
                        bwm.i(41, "Annotation argument value cannot be null (", vfhVar);
                        return null;
                    }
                } else if (vfhVar.G()) {
                    objU = null;
                } else {
                    if (!vfhVar.D()) {
                        i1f.i(vfhVar, "No argument provided for a required parameter: ");
                        return null;
                    }
                    objU = fos.u(vfhVar.getType());
                }
                arrayList.add(objU);
            }
            yw3 yw3VarX = x();
            if (yw3VarX == null) {
                ktg.o(this, "This callable does not support a default call: ");
                return null;
            }
            try {
                return yw3VarX.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e) {
                throw new IllegalCallableAccessException(e);
            }
        }
        List<vfh> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return v().call(isSuspend() ? new Continuation[]{null} : new Continuation[0]);
            } catch (IllegalAccessException e2) {
                throw new IllegalCallableAccessException(e2);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        if (fos.I(this)) {
            Member memberB = v().b();
            Constructor constructor = memberB instanceof Constructor ? (Constructor) memberB : null;
            if (constructor == null || !d0f.y0(constructor)) {
                i = 0;
            } else {
                i = 1;
            }
        } else {
            i = 0;
        }
        int i2 = size + i;
        Object[] objArr = (Object[]) ((Object[]) this.c.invoke()).clone();
        if (isSuspend() || i != 0) {
            objArr[parameters2.size()] = null;
        }
        int i3 = 0;
        for (vfh vfhVar2 : parameters2) {
            if (map.containsKey(vfhVar2)) {
                objArr[vfhVar2.getIndex()] = map.get(vfhVar2);
            } else if (vfhVar2.G()) {
                int i4 = (i3 / 32) + i2;
                Object obj = objArr[i4];
                obj.getClass();
                objArr[i4] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i3 % 32)));
                z = true;
            } else if (!vfhVar2.D()) {
                i1f.i(vfhVar2, "No argument provided for a required parameter: ");
                return null;
            }
            if (vfhVar2.b() == ufh.VALUE || vfhVar2.b() == ufh.CONTEXT) {
                i3++;
            }
        }
        if (!z) {
            try {
                return v().call(Arrays.copyOf(objArr, size));
            } catch (IllegalAccessException e3) {
                throw new IllegalCallableAccessException(e3);
            }
        }
        yw3 yw3VarX2 = x();
        if (yw3VarX2 == null) {
            ktg.o(this, "This callable does not support a default call: ");
            return null;
        }
        try {
            return yw3VarX2.call(objArr);
        } catch (IllegalAccessException e4) {
            throw new IllegalCallableAccessException(e4);
        }
    }

    @Override // defpackage.aeh
    public final boolean isAbstract() {
        return k() == h6l.ABSTRACT;
    }

    @Override // defpackage.aeh
    public final boolean isFinal() {
        return k() == h6l.FINAL;
    }

    @Override // defpackage.aeh
    public final boolean isOpen() {
        return k() == h6l.OPEN;
    }
}
