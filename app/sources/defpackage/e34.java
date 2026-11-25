package defpackage;

import com.google.android.filament.utils.Float2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e34 {
    public Float2 a;
    public Float2 b;
    public int c;

    public e34() {
        Float2 float2 = new Float2(0.0f);
        Float2 float3 = new Float2(0.0f);
        this.a = float2;
        this.b = float3;
        this.c = 0;
    }

    public final Float2 a() {
        Float2 float2 = this.a;
        Float2 float3 = this.b;
        float x = float2.getX();
        float x2 = float3.getX() * 0.5f;
        float y = float2.getY();
        return new Float2(x2 + (x * 0.5f), (float3.getY() * 0.5f) + (y * 0.5f));
    }

    public final float b() {
        Float2 float2 = this.a;
        Float2 float3 = this.b;
        Float2 float4 = new Float2(float2.getX() - float3.getX(), float2.getY() - float3.getY());
        return (float) Math.sqrt((float4.getY() * float4.getY()) + (float4.getX() * float4.getX()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e34)) {
            return false;
        }
        e34 e34Var = (e34) obj;
        return Intrinsics.f(this.a, e34Var.a) && Intrinsics.f(this.b, e34Var.b) && this.c == e34Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        Float2 float2 = this.a;
        Float2 float3 = this.b;
        int i = this.c;
        StringBuilder sb = new StringBuilder("TouchPair(pt0=");
        sb.append(float2);
        sb.append(", pt1=");
        sb.append(float3);
        sb.append(", count=");
        return d6e.q(sb, ")", i);
    }
}
