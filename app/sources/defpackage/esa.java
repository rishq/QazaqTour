package defpackage;

import java.util.Arrays;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class esa implements egh {
    public final Enum[] a;
    public vra b;
    public final v2y c;

    public esa(String str, Enum[] enumArr) {
        str.getClass();
        enumArr.getClass();
        this.a = enumArr;
        this.c = myh.b(new p2a(this, str, (byte) 2));
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iC = xh8Var.C(getDescriptor());
        Enum[] enumArr = this.a;
        if (iC >= 0 && iC < enumArr.length) {
            return enumArr[iC];
        }
        throw new SerializationException(iC + " is not among valid " + getDescriptor().i() + " enum values, values size is " + enumArr.length);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return (emv) this.c.getValue();
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        Enum r5 = (Enum) obj;
        r5.getClass();
        Enum[] enumArr = this.a;
        int iD = w52.D(enumArr, r5);
        if (iD != -1) {
            taaVar.n(getDescriptor(), iD);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r5);
        String strI = getDescriptor().i();
        String string = Arrays.toString(enumArr);
        string.getClass();
        sb.append(" is not a valid enum ");
        sb.append(strI);
        sb.append(", must be one of ");
        sb.append(string);
        throw new SerializationException(sb.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().i() + '>';
    }
}
