package com.canhub.cropper;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.TypedValue;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.cy3;
import defpackage.d6e;
import defpackage.dx6;
import defpackage.ex6;
import defpackage.h18;
import defpackage.k530;
import defpackage.uw6;
import defpackage.ww6;
import defpackage.xw6;
import defpackage.y9a;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/canhub/cropper/CropImageOptions;", "Landroid/os/Parcelable;", "cropper_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CropImageOptions implements Parcelable {
    public static final Parcelable.Creator<CropImageOptions> CREATOR = new a();
    public final float A;
    public final boolean A1;
    public final int B;
    public final CharSequence B1;
    public final int C;
    public final int C1;
    public final float D;
    public final boolean D1;
    public final int E;
    public final boolean E1;
    public final int F;
    public final String F1;
    public final int G;
    public final List G1;
    public final int H;
    public final float H1;
    public final int I;
    public final int I1;
    public final int J;
    public final String J1;
    public final int K;
    public final int K1;
    public final int L;
    public final Integer L1;
    public final CharSequence M;
    public final Integer M1;
    public final int N;
    public final Integer N1;
    public final Integer O;
    public final Integer O1;
    public final Uri P;
    public final Bitmap.CompressFormat Q;
    public final int R;
    public final int S;
    public final int T;
    public final dx6 U;
    public final boolean V;
    public final Rect W;
    public final int X;
    public final boolean Y;
    public final boolean Z;
    public final boolean b;
    public final boolean c;
    public final ww6 d;
    public final uw6 e;
    public final float f;
    public final float g;
    public final float h;
    public final xw6 i;
    public final boolean i1;
    public final ex6 j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final int r;
    public final float s;
    public final boolean t;
    public final int u;
    public final int v;
    public final float w;
    public final int x;
    public final float y;
    public final int y1;
    public final float z;
    public final boolean z1;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<CropImageOptions> {
        @Override // android.os.Parcelable.Creator
        public final CropImageOptions createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            parcel.getClass();
            boolean z8 = parcel.readInt() != 0;
            boolean z9 = parcel.readInt() != 0;
            ww6 ww6VarValueOf = ww6.valueOf(parcel.readString());
            uw6 uw6VarValueOf = uw6.valueOf(parcel.readString());
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            boolean z10 = true;
            float f3 = parcel.readFloat();
            xw6 xw6VarValueOf = xw6.valueOf(parcel.readString());
            ex6 ex6VarValueOf = ex6.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                z10 = false;
            }
            boolean z11 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                z = false;
                z3 = z10;
                z2 = z3;
            } else {
                z = false;
                z2 = z10;
                z3 = false;
            }
            int i = parcel.readInt();
            boolean z12 = parcel.readInt() != 0 ? z2 : z;
            if (parcel.readInt() != 0) {
                z = z2;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            int i2 = parcel.readInt();
            boolean z13 = z;
            float f4 = parcel.readFloat();
            if (parcel.readInt() == 0) {
                z2 = z13;
            }
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            boolean z14 = z2;
            float f5 = parcel.readFloat();
            int i5 = parcel.readInt();
            float f6 = parcel.readFloat();
            float f7 = parcel.readFloat();
            float f8 = parcel.readFloat();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            float f9 = parcel.readFloat();
            int i8 = parcel.readInt();
            int i9 = parcel.readInt();
            int i10 = parcel.readInt();
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            int i13 = parcel.readInt();
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            boolean z15 = z8;
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            CharSequence charSequence = (CharSequence) creator.createFromParcel(parcel);
            int i16 = parcel.readInt();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            boolean z16 = z9;
            Uri uri = (Uri) parcel.readParcelable(CropImageOptions.class.getClassLoader());
            Bitmap.CompressFormat compressFormatValueOf = Bitmap.CompressFormat.valueOf(parcel.readString());
            Integer num = numValueOf;
            int i17 = parcel.readInt();
            int i18 = parcel.readInt();
            int i19 = parcel.readInt();
            dx6 dx6VarValueOf = dx6.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                z4 = z13;
                z5 = z14;
            } else {
                z4 = z13;
                z5 = z4;
            }
            Rect rect = (Rect) parcel.readParcelable(CropImageOptions.class.getClassLoader());
            int i20 = parcel.readInt();
            boolean z17 = parcel.readInt() != 0 ? z14 : z4;
            if (parcel.readInt() != 0) {
                z6 = z14;
                z7 = z6;
            } else {
                z6 = z14;
                z7 = z4;
            }
            if (parcel.readInt() != 0) {
                z4 = z6;
            }
            int i21 = parcel.readInt();
            boolean z18 = parcel.readInt() != 0 ? z6 : z4;
            if (parcel.readInt() == 0) {
                z6 = z4;
            }
            CharSequence charSequence2 = (CharSequence) creator.createFromParcel(parcel);
            int i22 = parcel.readInt();
            boolean z19 = parcel.readInt() != 0 ? z6 : z4;
            if (parcel.readInt() == 0) {
                z6 = z4;
            }
            Integer numValueOf2 = null;
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            float f10 = parcel.readFloat();
            int i23 = parcel.readInt();
            String string2 = parcel.readString();
            int i24 = parcel.readInt();
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf4 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf5 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new CropImageOptions(z15, z16, ww6VarValueOf, uw6VarValueOf, f, f2, f3, xw6VarValueOf, ex6VarValueOf, z10, z11, z3, i, z12, z, z2, i2, f4, z2, i3, i4, f5, i5, f6, f7, f8, i6, i7, f9, i8, i9, i10, i11, i12, i13, i14, i15, charSequence, i16, num, uri, compressFormatValueOf, i17, i18, i19, dx6VarValueOf, z5, rect, i20, z17, z7, z4, i21, z18, z6, charSequence2, i22, z19, z6, string, arrayListCreateStringArrayList, f10, i23, string2, i24, numValueOf3, numValueOf4, numValueOf5, numValueOf2);
        }

        @Override // android.os.Parcelable.Creator
        public final CropImageOptions[] newArray(int i) {
            return new CropImageOptions[i];
        }
    }

    public CropImageOptions(ww6 ww6Var, uw6 uw6Var, float f, float f2, float f3, xw6 xw6Var, ex6 ex6Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, float f4, boolean z7, int i2, int i3, float f5, int i4, float f6, float f7, float f8, int i5, int i6, float f9, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z8, boolean z9, float f10, int i15, String str, int i16, int i17) {
        this(true, true, (i16 & 4) != 0 ? ww6.RECTANGLE : ww6Var, (i16 & 8) != 0 ? uw6.RECTANGLE : uw6Var, (i16 & 16) != 0 ? TypedValue.applyDimension(1, 10.0f, Resources.getSystem().getDisplayMetrics()) : f, (i16 & 32) != 0 ? TypedValue.applyDimension(1, 3.0f, Resources.getSystem().getDisplayMetrics()) : f2, (i16 & 64) != 0 ? TypedValue.applyDimension(1, 24.0f, Resources.getSystem().getDisplayMetrics()) : f3, (i16 & 128) != 0 ? xw6.ON : xw6Var, (i16 & 256) != 0 ? ex6.FIT_CENTER : ex6Var, (i16 & 512) != 0 ? true : z, (i16 & 1024) != 0 ? false : z2, (i16 & 2048) != 0 ? true : z3, Color.rgb(153, 51, 153), (i16 & 8192) != 0 ? true : z4, (i16 & 16384) != 0 ? false : z5, (32768 & i16) != 0 ? true : z6, (65536 & i16) != 0 ? 4 : i, (131072 & i16) != 0 ? 0.0f : f4, (262144 & i16) != 0 ? false : z7, (524288 & i16) != 0 ? 1 : i2, (1048576 & i16) != 0 ? 1 : i3, (i16 & 2097152) != 0 ? TypedValue.applyDimension(1, 3.0f, Resources.getSystem().getDisplayMetrics()) : f5, (i16 & 4194304) != 0 ? Color.argb(170, 255, 255, 255) : i4, (8388608 & i16) != 0 ? TypedValue.applyDimension(1, 2.0f, Resources.getSystem().getDisplayMetrics()) : f6, (16777216 & i16) != 0 ? TypedValue.applyDimension(1, 5.0f, Resources.getSystem().getDisplayMetrics()) : f7, (33554432 & i16) != 0 ? TypedValue.applyDimension(1, 14.0f, Resources.getSystem().getDisplayMetrics()) : f8, (67108864 & i16) != 0 ? -1 : i5, (134217728 & i16) != 0 ? -1 : i6, (268435456 & i16) != 0 ? TypedValue.applyDimension(1, 1.0f, Resources.getSystem().getDisplayMetrics()) : f9, (i16 & 536870912) != 0 ? Color.argb(170, 255, 255, 255) : i7, (i16 & Pow2.MAX_POW2) != 0 ? Color.argb(119, 0, 0, 0) : i8, (i16 & Level.ALL_INT) != 0 ? (int) TypedValue.applyDimension(1, 42.0f, Resources.getSystem().getDisplayMetrics()) : i9, (i17 & 1) != 0 ? (int) TypedValue.applyDimension(1, 42.0f, Resources.getSystem().getDisplayMetrics()) : i10, (i17 & 2) != 0 ? 40 : i11, (i17 & 4) != 0 ? 40 : i12, (i17 & 8) != 0 ? 99999 : i13, (i17 & 16) != 0 ? 99999 : i14, "", 0, null, null, Bitmap.CompressFormat.JPEG, 90, 0, 0, dx6.NONE, false, null, -1, true, true, false, 90, (i17 & 2097152) != 0 ? false : z8, (i17 & 4194304) != 0 ? false : z9, null, 0, false, false, null, y9a.b, (i17 & 536870912) != 0 ? TypedValue.applyDimension(2, 20.0f, Resources.getSystem().getDisplayMetrics()) : f10, (i17 & Pow2.MAX_POW2) != 0 ? -1 : i15, (i17 & Level.ALL_INT) != 0 ? "" : str, -1, null, null, null, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CropImageOptions)) {
            return false;
        }
        CropImageOptions cropImageOptions = (CropImageOptions) obj;
        return this.b == cropImageOptions.b && this.c == cropImageOptions.c && this.d == cropImageOptions.d && this.e == cropImageOptions.e && Float.compare(this.f, cropImageOptions.f) == 0 && Float.compare(this.g, cropImageOptions.g) == 0 && Float.compare(this.h, cropImageOptions.h) == 0 && this.i == cropImageOptions.i && this.j == cropImageOptions.j && this.k == cropImageOptions.k && this.l == cropImageOptions.l && this.m == cropImageOptions.m && this.n == cropImageOptions.n && this.o == cropImageOptions.o && this.p == cropImageOptions.p && this.q == cropImageOptions.q && this.r == cropImageOptions.r && Float.compare(this.s, cropImageOptions.s) == 0 && this.t == cropImageOptions.t && this.u == cropImageOptions.u && this.v == cropImageOptions.v && Float.compare(this.w, cropImageOptions.w) == 0 && this.x == cropImageOptions.x && Float.compare(this.y, cropImageOptions.y) == 0 && Float.compare(this.z, cropImageOptions.z) == 0 && Float.compare(this.A, cropImageOptions.A) == 0 && this.B == cropImageOptions.B && this.C == cropImageOptions.C && Float.compare(this.D, cropImageOptions.D) == 0 && this.E == cropImageOptions.E && this.F == cropImageOptions.F && this.G == cropImageOptions.G && this.H == cropImageOptions.H && this.I == cropImageOptions.I && this.J == cropImageOptions.J && this.K == cropImageOptions.K && this.L == cropImageOptions.L && Intrinsics.f(this.M, cropImageOptions.M) && this.N == cropImageOptions.N && Intrinsics.f(this.O, cropImageOptions.O) && Intrinsics.f(this.P, cropImageOptions.P) && this.Q == cropImageOptions.Q && this.R == cropImageOptions.R && this.S == cropImageOptions.S && this.T == cropImageOptions.T && this.U == cropImageOptions.U && this.V == cropImageOptions.V && Intrinsics.f(this.W, cropImageOptions.W) && this.X == cropImageOptions.X && this.Y == cropImageOptions.Y && this.Z == cropImageOptions.Z && this.i1 == cropImageOptions.i1 && this.y1 == cropImageOptions.y1 && this.z1 == cropImageOptions.z1 && this.A1 == cropImageOptions.A1 && Intrinsics.f(this.B1, cropImageOptions.B1) && this.C1 == cropImageOptions.C1 && this.D1 == cropImageOptions.D1 && this.E1 == cropImageOptions.E1 && Intrinsics.f(this.F1, cropImageOptions.F1) && Intrinsics.f(this.G1, cropImageOptions.G1) && Float.compare(this.H1, cropImageOptions.H1) == 0 && this.I1 == cropImageOptions.I1 && Intrinsics.f(this.J1, cropImageOptions.J1) && this.K1 == cropImageOptions.K1 && Intrinsics.f(this.L1, cropImageOptions.L1) && Intrinsics.f(this.M1, cropImageOptions.M1) && Intrinsics.f(this.N1, cropImageOptions.N1) && Intrinsics.f(this.O1, cropImageOptions.O1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v109 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25, types: [int] */
    /* JADX WARN: Type inference failed for: r1v27, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v31, types: [int] */
    /* JADX WARN: Type inference failed for: r1v62, types: [int] */
    /* JADX WARN: Type inference failed for: r1v68, types: [int] */
    /* JADX WARN: Type inference failed for: r1v70, types: [int] */
    /* JADX WARN: Type inference failed for: r1v72, types: [int] */
    /* JADX WARN: Type inference failed for: r1v75, types: [int] */
    /* JADX WARN: Type inference failed for: r1v77, types: [int] */
    /* JADX WARN: Type inference failed for: r1v82, types: [int] */
    /* JADX WARN: Type inference failed for: r1v84, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v14, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16, types: [int] */
    /* JADX WARN: Type inference failed for: r3v18, types: [int] */
    /* JADX WARN: Type inference failed for: r3v21, types: [int] */
    /* JADX WARN: Type inference failed for: r3v23, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25, types: [int] */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v21, types: [int] */
    /* JADX WARN: Type inference failed for: r4v23, types: [int] */
    /* JADX WARN: Type inference failed for: r4v25, types: [int] */
    /* JADX WARN: Type inference failed for: r4v28, types: [int] */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v36, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    public final int hashCode() {
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = r1 * 31;
        boolean z2 = this.c;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int iHashCode = (this.j.hashCode() + ((this.i.hashCode() + h18.b(h18.b(h18.b((this.e.hashCode() + ((this.d.hashCode() + ((i + r3) * 31)) * 31)) * 31, this.f, 31), this.g, 31), this.h, 31)) * 31)) * 31;
        boolean z3 = this.k;
        ?? r4 = z3;
        if (z3) {
            r4 = 1;
        }
        int i2 = (iHashCode + r4) * 31;
        boolean z4 = this.l;
        ?? r5 = z4;
        if (z4) {
            r5 = 1;
        }
        int i3 = (i2 + r5) * 31;
        boolean z5 = this.m;
        ?? r6 = z5;
        if (z5) {
            r6 = 1;
        }
        int iA = d6e.a(this.n, (i3 + r6) * 31, 31);
        boolean z6 = this.o;
        ?? r7 = z6;
        if (z6) {
            r7 = 1;
        }
        int i4 = (iA + r7) * 31;
        boolean z7 = this.p;
        ?? r8 = z7;
        if (z7) {
            r8 = 1;
        }
        int i5 = (i4 + r8) * 31;
        boolean z8 = this.q;
        ?? r9 = z8;
        if (z8) {
            r9 = 1;
        }
        int iB = h18.b(d6e.a(this.r, (i5 + r9) * 31, 31), this.s, 31);
        boolean z9 = this.t;
        ?? r10 = z9;
        if (z9) {
            r10 = 1;
        }
        int iA2 = d6e.a(this.N, cy3.b(d6e.a(this.L, d6e.a(this.K, d6e.a(this.J, d6e.a(this.I, d6e.a(this.H, d6e.a(this.G, d6e.a(this.F, d6e.a(this.E, h18.b(d6e.a(this.C, d6e.a(this.B, h18.b(h18.b(h18.b(d6e.a(this.x, h18.b(d6e.a(this.v, d6e.a(this.u, (iB + r10) * 31, 31), 31), this.w, 31), 31), this.y, 31), this.z, 31), this.A, 31), 31), 31), this.D, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.M), 31);
        Integer num = this.O;
        int iHashCode2 = (iA2 + (num == null ? 0 : num.hashCode())) * 31;
        Uri uri = this.P;
        int iHashCode3 = (this.U.hashCode() + d6e.a(this.T, d6e.a(this.S, d6e.a(this.R, (this.Q.hashCode() + ((iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31)) * 31, 31), 31), 31)) * 31;
        boolean z10 = this.V;
        ?? r2 = z10;
        if (z10) {
            r2 = 1;
        }
        int i6 = (iHashCode3 + r2) * 31;
        Rect rect = this.W;
        int iA3 = d6e.a(this.X, (i6 + (rect == null ? 0 : rect.hashCode())) * 31, 31);
        boolean z11 = this.Y;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i7 = (iA3 + r11) * 31;
        boolean z12 = this.Z;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i8 = (i7 + r12) * 31;
        boolean z13 = this.i1;
        ?? r13 = z13;
        if (z13) {
            r13 = 1;
        }
        int iA4 = d6e.a(this.y1, (i8 + r13) * 31, 31);
        boolean z14 = this.z1;
        ?? r14 = z14;
        if (z14) {
            r14 = 1;
        }
        int i9 = (iA4 + r14) * 31;
        boolean z15 = this.A1;
        ?? r15 = z15;
        if (z15) {
            r15 = 1;
        }
        int i10 = (i9 + r15) * 31;
        CharSequence charSequence = this.B1;
        int iA5 = d6e.a(this.C1, (i10 + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31);
        boolean z16 = this.D1;
        ?? r16 = z16;
        if (z16) {
            r16 = 1;
        }
        int i11 = (iA5 + r16) * 31;
        boolean z17 = this.E1;
        int i12 = (i11 + (z17 ? 1 : z17)) * 31;
        String str = this.F1;
        int iHashCode4 = (i12 + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.G1;
        int iA6 = d6e.a(this.I1, h18.b((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31, this.H1, 31), 31);
        String str2 = this.J1;
        int iA7 = d6e.a(this.K1, (iA6 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        Integer num2 = this.L1;
        int iHashCode5 = (iA7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.M1;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.N1;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.O1;
        return iHashCode7 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        return "CropImageOptions(imageSourceIncludeGallery=" + this.b + ", imageSourceIncludeCamera=" + this.c + ", cropShape=" + this.d + ", cornerShape=" + this.e + ", cropCornerRadius=" + this.f + ", snapRadius=" + this.g + ", touchRadius=" + this.h + ", guidelines=" + this.i + ", scaleType=" + this.j + ", showCropOverlay=" + this.k + ", showCropLabel=" + this.l + ", showProgressBar=" + this.m + ", progressBarColor=" + this.n + ", autoZoomEnabled=" + this.o + ", multiTouchEnabled=" + this.p + ", centerMoveEnabled=" + this.q + ", maxZoom=" + this.r + ", initialCropWindowPaddingRatio=" + this.s + ", fixAspectRatio=" + this.t + ", aspectRatioX=" + this.u + ", aspectRatioY=" + this.v + ", borderLineThickness=" + this.w + ", borderLineColor=" + this.x + ", borderCornerThickness=" + this.y + ", borderCornerOffset=" + this.z + ", borderCornerLength=" + this.A + ", borderCornerColor=" + this.B + ", circleCornerFillColorHexValue=" + this.C + ", guidelinesThickness=" + this.D + ", guidelinesColor=" + this.E + ", backgroundColor=" + this.F + ", minCropWindowWidth=" + this.G + ", minCropWindowHeight=" + this.H + ", minCropResultWidth=" + this.I + ", minCropResultHeight=" + this.J + ", maxCropResultWidth=" + this.K + ", maxCropResultHeight=" + this.L + ", activityTitle=" + ((Object) this.M) + ", activityMenuIconColor=" + this.N + ", activityMenuTextColor=" + this.O + ", customOutputUri=" + this.P + ", outputCompressFormat=" + this.Q + ", outputCompressQuality=" + this.R + ", outputRequestWidth=" + this.S + ", outputRequestHeight=" + this.T + ", outputRequestSizeOptions=" + this.U + ", noOutputImage=" + this.V + ", initialCropWindowRectangle=" + this.W + ", initialRotation=" + this.X + ", allowRotation=" + this.Y + ", allowFlipping=" + this.Z + ", allowCounterRotation=" + this.i1 + ", rotationDegrees=" + this.y1 + ", flipHorizontally=" + this.z1 + ", flipVertically=" + this.A1 + ", cropMenuCropButtonTitle=" + ((Object) this.B1) + ", cropMenuCropButtonIcon=" + this.C1 + ", skipEditing=" + this.D1 + ", showIntentChooser=" + this.E1 + ", intentChooserTitle=" + this.F1 + ", intentChooserPriorityList=" + this.G1 + ", cropperLabelTextSize=" + this.H1 + ", cropperLabelTextColor=" + this.I1 + ", cropperLabelText=" + this.J1 + ", activityBackgroundColor=" + this.K1 + ", toolbarColor=" + this.L1 + ", toolbarTitleColor=" + this.M1 + ", toolbarBackButtonColor=" + this.N1 + ", toolbarTintColor=" + this.O1 + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.b ? 1 : 0);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeString(this.d.name());
        parcel.writeString(this.e.name());
        parcel.writeFloat(this.f);
        parcel.writeFloat(this.g);
        parcel.writeFloat(this.h);
        parcel.writeString(this.i.name());
        parcel.writeString(this.j.name());
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeInt(this.m ? 1 : 0);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o ? 1 : 0);
        parcel.writeInt(this.p ? 1 : 0);
        parcel.writeInt(this.q ? 1 : 0);
        parcel.writeInt(this.r);
        parcel.writeFloat(this.s);
        parcel.writeInt(this.t ? 1 : 0);
        parcel.writeInt(this.u);
        parcel.writeInt(this.v);
        parcel.writeFloat(this.w);
        parcel.writeInt(this.x);
        parcel.writeFloat(this.y);
        parcel.writeFloat(this.z);
        parcel.writeFloat(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        parcel.writeFloat(this.D);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
        parcel.writeInt(this.H);
        parcel.writeInt(this.I);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        TextUtils.writeToParcel(this.M, parcel, i);
        parcel.writeInt(this.N);
        Integer num = this.O;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeParcelable(this.P, i);
        parcel.writeString(this.Q.name());
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
        parcel.writeString(this.U.name());
        parcel.writeInt(this.V ? 1 : 0);
        parcel.writeParcelable(this.W, i);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y ? 1 : 0);
        parcel.writeInt(this.Z ? 1 : 0);
        parcel.writeInt(this.i1 ? 1 : 0);
        parcel.writeInt(this.y1);
        parcel.writeInt(this.z1 ? 1 : 0);
        parcel.writeInt(this.A1 ? 1 : 0);
        TextUtils.writeToParcel(this.B1, parcel, i);
        parcel.writeInt(this.C1);
        parcel.writeInt(this.D1 ? 1 : 0);
        parcel.writeInt(this.E1 ? 1 : 0);
        parcel.writeString(this.F1);
        parcel.writeStringList(this.G1);
        parcel.writeFloat(this.H1);
        parcel.writeInt(this.I1);
        parcel.writeString(this.J1);
        parcel.writeInt(this.K1);
        Integer num2 = this.L1;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.M1;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        Integer num4 = this.N1;
        if (num4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num4.intValue());
        }
        Integer num5 = this.O1;
        if (num5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num5.intValue());
        }
    }

    public CropImageOptions(boolean z, boolean z2, ww6 ww6Var, uw6 uw6Var, float f, float f2, float f3, xw6 xw6Var, ex6 ex6Var, boolean z3, boolean z4, boolean z5, int i, boolean z6, boolean z7, boolean z8, int i2, float f4, boolean z9, int i3, int i4, float f5, int i5, float f6, float f7, float f8, int i6, int i7, float f9, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, CharSequence charSequence, int i16, Integer num, Uri uri, Bitmap.CompressFormat compressFormat, int i17, int i18, int i19, dx6 dx6Var, boolean z10, Rect rect, int i20, boolean z11, boolean z12, boolean z13, int i21, boolean z14, boolean z15, CharSequence charSequence2, int i22, boolean z16, boolean z17, String str, List list, float f10, int i23, String str2, int i24, Integer num2, Integer num3, Integer num4, Integer num5) {
        ww6Var.getClass();
        uw6Var.getClass();
        xw6Var.getClass();
        ex6Var.getClass();
        charSequence.getClass();
        compressFormat.getClass();
        dx6Var.getClass();
        this.b = z;
        this.c = z2;
        this.d = ww6Var;
        this.e = uw6Var;
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = xw6Var;
        this.j = ex6Var;
        this.k = z3;
        this.l = z4;
        this.m = z5;
        this.n = i;
        this.o = z6;
        this.p = z7;
        this.q = z8;
        this.r = i2;
        this.s = f4;
        this.t = z9;
        this.u = i3;
        this.v = i4;
        this.w = f5;
        this.x = i5;
        this.y = f6;
        this.z = f7;
        this.A = f8;
        this.B = i6;
        this.C = i7;
        this.D = f9;
        this.E = i8;
        this.F = i9;
        this.G = i10;
        this.H = i11;
        this.I = i12;
        this.J = i13;
        this.K = i14;
        this.L = i15;
        this.M = charSequence;
        this.N = i16;
        this.O = num;
        this.P = uri;
        this.Q = compressFormat;
        this.R = i17;
        this.S = i18;
        this.T = i19;
        this.U = dx6Var;
        this.V = z10;
        this.W = rect;
        this.X = i20;
        this.Y = z11;
        this.Z = z12;
        this.i1 = z13;
        this.y1 = i21;
        this.z1 = z14;
        this.A1 = z15;
        this.B1 = charSequence2;
        this.C1 = i22;
        this.D1 = z16;
        this.E1 = z17;
        this.F1 = str;
        this.G1 = list;
        this.H1 = f10;
        this.I1 = i23;
        this.J1 = str2;
        this.K1 = i24;
        this.L1 = num2;
        this.M1 = num3;
        this.N1 = num4;
        this.O1 = num5;
        if (i2 < 0) {
            k530.l("Cannot set max zoom to a number < 1");
            throw null;
        }
        if (f3 < 0.0f) {
            k530.l("Cannot set touch radius value to a number <= 0 ");
            throw null;
        }
        if (f4 < 0.0f || f4 >= 0.5d) {
            k530.l("Cannot set initial crop window padding value to a number < 0 or >= 0.5");
            throw null;
        }
        if (i3 <= 0) {
            k530.l("Cannot set aspect ratio value to a number less than or equal to 0.");
            throw null;
        }
        if (i4 <= 0) {
            k530.l("Cannot set aspect ratio value to a number less than or equal to 0.");
            throw null;
        }
        if (f5 < 0.0f) {
            k530.l("Cannot set line thickness value to a number less than 0.");
            throw null;
        }
        if (f6 < 0.0f) {
            k530.l("Cannot set corner thickness value to a number less than 0.");
            throw null;
        }
        if (f9 < 0.0f) {
            k530.l("Cannot set guidelines thickness value to a number less than 0.");
            throw null;
        }
        if (i11 < 0) {
            k530.l("Cannot set min crop window height value to a number < 0 ");
            throw null;
        }
        if (i12 < 0) {
            k530.l("Cannot set min crop result width value to a number < 0 ");
            throw null;
        }
        if (i13 < 0) {
            k530.l("Cannot set min crop result height value to a number < 0 ");
            throw null;
        }
        if (i14 < i12) {
            k530.l("Cannot set max crop result width to smaller value than min crop result width");
            throw null;
        }
        if (i15 < i13) {
            k530.l("Cannot set max crop result height to smaller value than min crop result height");
            throw null;
        }
        if (i18 < 0) {
            k530.l("Cannot set request width value to a number < 0 ");
            throw null;
        }
        if (i19 < 0) {
            k530.l("Cannot set request height value to a number < 0 ");
            throw null;
        }
        if (i21 < 0 || i21 > 360) {
            k530.l("Cannot set rotation degrees value to a number < 0 or > 360");
            throw null;
        }
    }
}
