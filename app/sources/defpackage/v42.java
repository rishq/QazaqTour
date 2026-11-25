package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spanned;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v42 implements u350, g750 {
    public final /* synthetic */ byte b;
    public int c;
    public long d;
    public Object e;

    public /* synthetic */ v42(lx30 lx30Var, long j, int i) {
        this.b = (byte) 3;
        this.e = lx30Var;
        this.d = j;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0156  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u350
    /* JADX INFO: renamed from: a */
    public void mo566a(Object obj) {
        long j;
        int i;
        long j2;
        int i2;
        switch (this.b) {
            case 3:
                lx30 lx30Var = (lx30) this.e;
                long j3 = this.d;
                int i3 = this.c;
                cx30 cx30Var = (cx30) obj;
                r670 r670Var = lx30Var.h;
                rd50 rd50Var = lx30Var.c;
                i150.c(r670Var);
                o160 o160Var = cx30Var.a;
                long j4 = cx30Var.c;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(o160Var.size());
                int i4 = 0;
                m160 m160VarListIterator = o160Var.listIterator(0);
                while (m160VarListIterator.hasNext()) {
                    yx40 yx40Var = (yx40) m160VarListIterator.next();
                    Bitmap bitmap = yx40Var.d;
                    Bundle bundle = new Bundle();
                    CharSequence charSequence = yx40Var.a;
                    if (charSequence != null) {
                        bundle.putCharSequence(yx40.p, charSequence);
                        if (charSequence instanceof Spanned) {
                            Spanned spanned = (Spanned) charSequence;
                            String str = ty40.a;
                            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                            i = i3;
                            j2 = j3;
                            rz40[] rz40VarArr = (rz40[]) spanned.getSpans(i4, spanned.length(), rz40.class);
                            int i5 = i4;
                            for (int length = rz40VarArr.length; i5 < length; length = length) {
                                rz40 rz40Var = rz40VarArr[i5];
                                rz40Var.getClass();
                                rz40[] rz40VarArr2 = rz40VarArr;
                                Bundle bundle2 = new Bundle();
                                bundle2.putString(rz40.c, rz40Var.a);
                                bundle2.putInt(rz40.d, rz40Var.b);
                                arrayList2.add(ty40.a(spanned, rz40Var, 1, bundle2));
                                i5++;
                                rz40VarArr = rz40VarArr2;
                            }
                            f050[] f050VarArr = (f050[]) spanned.getSpans(0, spanned.length(), f050.class);
                            int i6 = 0;
                            for (int length2 = f050VarArr.length; i6 < length2; length2 = length2) {
                                f050 f050Var = f050VarArr[i6];
                                f050Var.getClass();
                                f050[] f050VarArr2 = f050VarArr;
                                Bundle bundle3 = new Bundle();
                                bundle3.putInt(f050.d, f050Var.a);
                                bundle3.putInt(f050.e, f050Var.b);
                                bundle3.putInt(f050.f, f050Var.c);
                                arrayList2.add(ty40.a(spanned, f050Var, 2, bundle3));
                                i6++;
                                f050VarArr = f050VarArr2;
                            }
                            iz40[] iz40VarArr = (iz40[]) spanned.getSpans(0, spanned.length(), iz40.class);
                            int i7 = 0;
                            for (int length3 = iz40VarArr.length; i7 < length3; length3 = length3) {
                                arrayList2.add(ty40.a(spanned, iz40VarArr[i7], 3, null));
                                i7++;
                                iz40VarArr = iz40VarArr;
                            }
                            t050[] t050VarArr = (t050[]) spanned.getSpans(0, spanned.length(), t050.class);
                            int i8 = 0;
                            for (int length4 = t050VarArr.length; i8 < length4; length4 = length4) {
                                t050 t050Var = t050VarArr[i8];
                                t050Var.getClass();
                                t050[] t050VarArr2 = t050VarArr;
                                Bundle bundle4 = new Bundle();
                                bundle4.putString(t050.b, t050Var.a);
                                arrayList2.add(ty40.a(spanned, t050Var, 4, bundle4));
                                i8++;
                                t050VarArr = t050VarArr2;
                            }
                            if (!arrayList2.isEmpty()) {
                                bundle.putParcelableArrayList(yx40.q, arrayList2);
                            }
                        } else {
                            i = i3;
                            j2 = j3;
                        }
                    } else {
                        i = i3;
                        j2 = j3;
                    }
                    bundle.putSerializable(yx40.r, yx40Var.b);
                    bundle.putSerializable(yx40.s, yx40Var.c);
                    bundle.putFloat(yx40.u, yx40Var.e);
                    bundle.putInt(yx40.v, yx40Var.f);
                    bundle.putInt(yx40.w, yx40Var.g);
                    bundle.putFloat(yx40.x, yx40Var.h);
                    bundle.putInt(yx40.y, yx40Var.i);
                    bundle.putInt(yx40.z, yx40Var.l);
                    bundle.putFloat(yx40.A, yx40Var.m);
                    bundle.putFloat(yx40.B, yx40Var.j);
                    bundle.putFloat(yx40.C, yx40Var.k);
                    bundle.putBoolean(yx40.E, false);
                    bundle.putInt(yx40.D, -16777216);
                    bundle.putInt(yx40.F, yx40Var.n);
                    bundle.putFloat(yx40.G, yx40Var.o);
                    if (bitmap != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        i2 = 0;
                        i150.f(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                        bundle.putByteArray(yx40.t, byteArrayOutputStream.toByteArray());
                    } else {
                        i2 = 0;
                    }
                    arrayList.add(bundle);
                    i4 = i2;
                    i3 = i;
                    j3 = j2;
                }
                int i9 = i3;
                long j5 = j3;
                int i10 = i4;
                Bundle bundle5 = new Bundle();
                bundle5.putParcelableArrayList("c", arrayList);
                bundle5.putLong(DateTokenConverter.CONVERTER_KEY, j4);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeBundle(bundle5);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                int length5 = bArrMarshall.length;
                rd50Var.h(length5, bArrMarshall);
                lx30Var.a.b(length5, rd50Var);
                long j6 = cx30Var.b;
                r670 r670Var2 = lx30Var.h;
                if (j6 == -9223372036854775807L) {
                    i150.f(r670Var2.r == Long.MAX_VALUE ? 1 : i10);
                    j = j5;
                } else {
                    long j7 = r670Var2.r;
                    j = j7 == Long.MAX_VALUE ? j5 + j6 : j7 + j6;
                }
                lx30Var.a.c(j, i9 | 1, length5, 0, null);
                break;
            default:
                ((ku60) obj).e((gu60) this.e, this.c, this.d);
                break;
        }
    }

    public /* synthetic */ v42(byte b) {
        this.b = b;
    }

    public /* synthetic */ v42(gu60 gu60Var, int i, long j, long j2) {
        this.b = (byte) 4;
        this.e = gu60Var;
        this.c = i;
        this.d = j;
    }

    public v42(int i, long j) {
        this.b = (byte) 1;
        this.c = i;
        this.d = j;
    }
}
