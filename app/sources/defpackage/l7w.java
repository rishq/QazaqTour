package defpackage;

import android.content.res.TypedArray;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l7w extends x0 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7w(byte b) {
        super(HttpConstants.CR);
        this.d = b;
        switch (b) {
            case 1:
                super(HttpConstants.CR);
                break;
            default:
                ((n7w) this.c).p = true;
                break;
        }
    }

    @Override // defpackage.x0
    public x0 j1(TypedArray typedArray) {
        switch (this.d) {
            case 1:
                n7w n7wVar = (n7w) this.c;
                super.j1(typedArray);
                if (typedArray.hasValue(2)) {
                    n7wVar.e = (typedArray.getColor(2, n7wVar.e) & 16777215) | (n7wVar.e & (-16777216));
                }
                if (typedArray.hasValue(12)) {
                    n7wVar.d = typedArray.getColor(12, n7wVar.d);
                }
                return this;
            default:
                return super.j1(typedArray);
        }
    }

    @Override // defpackage.x0
    public final x0 q1() {
        byte b = this.d;
        return this;
    }
}
