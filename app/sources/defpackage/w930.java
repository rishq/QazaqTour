package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w930 implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ivt c;
    public final /* synthetic */ x930 d;

    public /* synthetic */ w930(x930 x930Var, ivt ivtVar, byte b) {
        this.b = b;
        this.d = x930Var;
        this.c = ivtVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.b;
        ivt ivtVar = this.c;
        x930 x930Var = this.d;
        int i = 1;
        switch (b) {
            case 0:
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) x930Var.a;
                workDatabase_Impl.c();
                try {
                    Cursor cursorA0 = khg.A0(workDatabase_Impl, ivtVar, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorA0.moveToNext()) {
                            String string = cursorA0.getString(0);
                            if (((ArrayList) map.get(string)) == null) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorA0.getString(0);
                            if (((ArrayList) map2.get(string2)) == null) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorA0.moveToPosition(-1);
                        x930Var.b(map);
                        x930Var.a(map2);
                        ArrayList arrayList = new ArrayList(cursorA0.getCount());
                        while (cursorA0.moveToNext()) {
                            String string3 = cursorA0.isNull(0) ? null : cursorA0.getString(0);
                            t830 t830VarG = jiz.g(cursorA0.getInt(i));
                            z58 z58VarA = z58.a(cursorA0.isNull(2) ? null : cursorA0.getBlob(2));
                            int i2 = cursorA0.getInt(3);
                            int i3 = cursorA0.getInt(4);
                            long j = cursorA0.getLong(13);
                            long j2 = cursorA0.getLong(14);
                            long j3 = cursorA0.getLong(15);
                            yy2 yy2VarD = jiz.d(cursorA0.getInt(16));
                            long j4 = cursorA0.getLong(17);
                            long j5 = cursorA0.getLong(18);
                            int i4 = cursorA0.getInt(19);
                            long j6 = cursorA0.getLong(20);
                            int i5 = cursorA0.getInt(21);
                            a96 a96Var = new a96(jiz.e(cursorA0.getInt(5)), cursorA0.getInt(6) != 0 ? i : 0, cursorA0.getInt(7) != 0 ? i : 0, cursorA0.getInt(8) != 0 ? i : 0, cursorA0.getInt(9) != 0 ? i : 0, cursorA0.getLong(10), cursorA0.getLong(11), jiz.b(cursorA0.isNull(12) ? null : cursorA0.getBlob(12)));
                            ArrayList arrayList2 = (ArrayList) map.get(cursorA0.getString(0));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = (ArrayList) map2.get(cursorA0.getString(0));
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList.add(new s930(string3, t830VarG, z58VarA, j, j2, j3, a96Var, i2, yy2VarD, j4, j5, i4, i3, j6, i5, arrayList2, arrayList3));
                            i = 1;
                        }
                        workDatabase_Impl.x();
                        cursorA0.close();
                        workDatabase_Impl.t();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorA0.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.t();
                    throw th2;
                }
            case 1:
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) x930Var.a;
                workDatabase_Impl2.c();
                try {
                    Cursor cursorA1 = khg.A0(workDatabase_Impl2, ivtVar, true);
                    try {
                        HashMap map3 = new HashMap();
                        HashMap map4 = new HashMap();
                        while (cursorA1.moveToNext()) {
                            String string4 = cursorA1.getString(0);
                            if (((ArrayList) map3.get(string4)) == null) {
                                map3.put(string4, new ArrayList());
                            }
                            String string5 = cursorA1.getString(0);
                            if (((ArrayList) map4.get(string5)) == null) {
                                map4.put(string5, new ArrayList());
                            }
                        }
                        cursorA1.moveToPosition(-1);
                        x930Var.b(map3);
                        x930Var.a(map4);
                        ArrayList arrayList4 = new ArrayList(cursorA1.getCount());
                        while (cursorA1.moveToNext()) {
                            String string6 = cursorA1.isNull(0) ? null : cursorA1.getString(0);
                            t830 t830VarG2 = jiz.g(cursorA1.getInt(1));
                            z58 z58VarA2 = z58.a(cursorA1.isNull(2) ? null : cursorA1.getBlob(2));
                            int i6 = cursorA1.getInt(3);
                            int i7 = cursorA1.getInt(4);
                            long j7 = cursorA1.getLong(13);
                            long j8 = cursorA1.getLong(14);
                            long j9 = cursorA1.getLong(15);
                            yy2 yy2VarD2 = jiz.d(cursorA1.getInt(16));
                            long j10 = cursorA1.getLong(17);
                            long j11 = cursorA1.getLong(18);
                            int i8 = cursorA1.getInt(19);
                            long j12 = cursorA1.getLong(20);
                            int i9 = cursorA1.getInt(21);
                            a96 a96Var2 = new a96(jiz.e(cursorA1.getInt(5)), cursorA1.getInt(6) != 0, cursorA1.getInt(7) != 0, cursorA1.getInt(8) != 0, cursorA1.getInt(9) != 0, cursorA1.getLong(10), cursorA1.getLong(11), jiz.b(cursorA1.isNull(12) ? null : cursorA1.getBlob(12)));
                            ArrayList arrayList5 = (ArrayList) map3.get(cursorA1.getString(0));
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            ArrayList arrayList6 = (ArrayList) map4.get(cursorA1.getString(0));
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList4.add(new s930(string6, t830VarG2, z58VarA2, j7, j8, j9, a96Var2, i6, yy2VarD2, j10, j11, i8, i7, j12, i9, arrayList5, arrayList6));
                        }
                        workDatabase_Impl2.x();
                        cursorA1.close();
                        workDatabase_Impl2.t();
                        return arrayList4;
                    } catch (Throwable th3) {
                        cursorA1.close();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    workDatabase_Impl2.t();
                    throw th4;
                }
            case 2:
                WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) x930Var.a;
                workDatabase_Impl3.c();
                try {
                    Cursor cursorA2 = khg.A0(workDatabase_Impl3, ivtVar, true);
                    try {
                        HashMap map5 = new HashMap();
                        HashMap map6 = new HashMap();
                        while (cursorA2.moveToNext()) {
                            String string7 = cursorA2.getString(0);
                            if (((ArrayList) map5.get(string7)) == null) {
                                map5.put(string7, new ArrayList());
                            }
                            String string8 = cursorA2.getString(0);
                            if (((ArrayList) map6.get(string8)) == null) {
                                map6.put(string8, new ArrayList());
                            }
                        }
                        cursorA2.moveToPosition(-1);
                        x930Var.b(map5);
                        x930Var.a(map6);
                        ArrayList arrayList7 = new ArrayList(cursorA2.getCount());
                        while (cursorA2.moveToNext()) {
                            String string9 = cursorA2.isNull(0) ? null : cursorA2.getString(0);
                            t830 t830VarG3 = jiz.g(cursorA2.getInt(1));
                            z58 z58VarA3 = z58.a(cursorA2.isNull(2) ? null : cursorA2.getBlob(2));
                            int i10 = cursorA2.getInt(3);
                            int i11 = cursorA2.getInt(4);
                            long j13 = cursorA2.getLong(13);
                            long j14 = cursorA2.getLong(14);
                            long j15 = cursorA2.getLong(15);
                            yy2 yy2VarD3 = jiz.d(cursorA2.getInt(16));
                            long j16 = cursorA2.getLong(17);
                            long j17 = cursorA2.getLong(18);
                            int i12 = cursorA2.getInt(19);
                            long j18 = cursorA2.getLong(20);
                            int i13 = cursorA2.getInt(21);
                            a96 a96Var3 = new a96(jiz.e(cursorA2.getInt(5)), cursorA2.getInt(6) != 0, cursorA2.getInt(7) != 0, cursorA2.getInt(8) != 0, cursorA2.getInt(9) != 0, cursorA2.getLong(10), cursorA2.getLong(11), jiz.b(cursorA2.isNull(12) ? null : cursorA2.getBlob(12)));
                            ArrayList arrayList8 = (ArrayList) map5.get(cursorA2.getString(0));
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            ArrayList arrayList9 = (ArrayList) map6.get(cursorA2.getString(0));
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            arrayList7.add(new s930(string9, t830VarG3, z58VarA3, j13, j14, j15, a96Var3, i10, yy2VarD3, j16, j17, i12, i11, j18, i13, arrayList8, arrayList9));
                        }
                        workDatabase_Impl3.x();
                        cursorA2.close();
                        workDatabase_Impl3.t();
                        return arrayList7;
                    } catch (Throwable th5) {
                        cursorA2.close();
                        throw th5;
                    }
                } catch (Throwable th6) {
                    workDatabase_Impl3.t();
                    throw th6;
                }
            default:
                WorkDatabase_Impl workDatabase_Impl4 = (WorkDatabase_Impl) x930Var.a;
                workDatabase_Impl4.c();
                try {
                    Cursor cursorA3 = khg.A0(workDatabase_Impl4, ivtVar, true);
                    try {
                        HashMap map7 = new HashMap();
                        HashMap map8 = new HashMap();
                        while (cursorA3.moveToNext()) {
                            String string10 = cursorA3.getString(0);
                            if (((ArrayList) map7.get(string10)) == null) {
                                map7.put(string10, new ArrayList());
                            }
                            String string11 = cursorA3.getString(0);
                            if (((ArrayList) map8.get(string11)) == null) {
                                map8.put(string11, new ArrayList());
                            }
                        }
                        cursorA3.moveToPosition(-1);
                        x930Var.b(map7);
                        x930Var.a(map8);
                        ArrayList arrayList10 = new ArrayList(cursorA3.getCount());
                        while (cursorA3.moveToNext()) {
                            String string12 = cursorA3.isNull(0) ? null : cursorA3.getString(0);
                            t830 t830VarG4 = jiz.g(cursorA3.getInt(1));
                            z58 z58VarA4 = z58.a(cursorA3.isNull(2) ? null : cursorA3.getBlob(2));
                            int i14 = cursorA3.getInt(3);
                            int i15 = cursorA3.getInt(4);
                            long j19 = cursorA3.getLong(13);
                            long j20 = cursorA3.getLong(14);
                            long j21 = cursorA3.getLong(15);
                            yy2 yy2VarD4 = jiz.d(cursorA3.getInt(16));
                            long j22 = cursorA3.getLong(17);
                            long j23 = cursorA3.getLong(18);
                            int i16 = cursorA3.getInt(19);
                            long j24 = cursorA3.getLong(20);
                            int i17 = cursorA3.getInt(21);
                            a96 a96Var4 = new a96(jiz.e(cursorA3.getInt(5)), cursorA3.getInt(6) != 0, cursorA3.getInt(7) != 0, cursorA3.getInt(8) != 0, cursorA3.getInt(9) != 0, cursorA3.getLong(10), cursorA3.getLong(11), jiz.b(cursorA3.isNull(12) ? null : cursorA3.getBlob(12)));
                            ArrayList arrayList11 = (ArrayList) map7.get(cursorA3.getString(0));
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                            }
                            ArrayList arrayList12 = (ArrayList) map8.get(cursorA3.getString(0));
                            if (arrayList12 == null) {
                                arrayList12 = new ArrayList();
                            }
                            arrayList10.add(new s930(string12, t830VarG4, z58VarA4, j19, j20, j21, a96Var4, i14, yy2VarD4, j22, j23, i16, i15, j24, i17, arrayList11, arrayList12));
                        }
                        workDatabase_Impl4.x();
                        cursorA3.close();
                        workDatabase_Impl4.t();
                        return arrayList10;
                    } catch (Throwable th7) {
                        cursorA3.close();
                        throw th7;
                    }
                } catch (Throwable th8) {
                    workDatabase_Impl4.t();
                    throw th8;
                }
        }
    }

    public final void finalize() {
        byte b = this.b;
        ivt ivtVar = this.c;
        switch (b) {
            case 0:
                ivtVar.b();
                break;
            case 1:
                ivtVar.b();
                break;
            case 2:
                ivtVar.b();
                break;
            default:
                ivtVar.b();
                break;
        }
    }
}
