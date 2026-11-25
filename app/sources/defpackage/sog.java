package defpackage;

import android.app.Activity;
import android.content.Intent;
import com.alltrails.alltrails.ui.contentlist.ContentListFragment;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.contentlist.listmapview.ListMapViewComposeFragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sog extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sog(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        Object value;
        Object objA;
        prg prgVar;
        String str;
        ys0 ys0Var;
        Object value2;
        Integer num;
        Integer num2;
        boolean zIsAssignableFrom = false;
        byte b = 1;
        switch (this.b) {
            case 0:
                uqg uqgVar = (uqg) this.receiver;
                uqgVar.D6(uqgVar.q);
                return Unit.a;
            case 1:
                ((uqg) ((pog) this.receiver)).C6();
                return Unit.a;
            case 2:
                e6x e6xVar = ((uqg) ((pog) this.receiver)).m;
                do {
                    value = e6xVar.getValue();
                    objA = (yrg) value;
                    if (objA instanceof prg) {
                        objA = prg.a((prg) objA, null, null, null, null, false, false, arg.a, null, null, 57343);
                    }
                } while (!e6xVar.k(value, objA));
                return Unit.a;
            case 3:
                dpg dpgVar = ((uqg) ((pog) this.receiver)).h;
                Activity activity = dpgVar.a;
                int i = SavedActivity.y1;
                u8h u8hVar = dpgVar.b;
                itl itlVar = new itl(qnl.Lists, null);
                Intent intent = new Intent(activity, (Class<?>) SavedActivity.class);
                nn1.C(intent, u8hVar, itlVar);
                intent.putExtra("saved_allow_back_to_previous_activity", true);
                activity.startActivity(intent);
                return Unit.a;
            case 4:
                ((uqg) ((pog) this.receiver)).G6();
                return Unit.a;
            case 5:
                ((uqg) ((pog) this.receiver)).G6();
                return Unit.a;
            case 6:
                ((uqg) ((pog) this.receiver)).G6();
                return Unit.a;
            case 7:
                ((uqg) ((pog) this.receiver)).B6();
                return Unit.a;
            case 8:
                ((uqg) ((pog) this.receiver)).B6();
                return Unit.a;
            case 9:
                uqg uqgVar2 = (uqg) ((pog) this.receiver);
                ps00 ps00Var = uqgVar2.r;
                String strE6 = uqgVar2.E6();
                String strF6 = uqgVar2.F6();
                ps00Var.getClass();
                strE6.getClass();
                ofy ofyVar = (ofy) ps00Var.c;
                caz cazVar = (caz) ps00Var.e;
                ofyVar.f(cazVar);
                try {
                    new laz(ofyVar, cazVar).a(new tz0(new jh20(strF6, (am0) ps00Var.k, strE6, qx0.InspirationalListPage)));
                    ofyVar.c(cazVar);
                    return Unit.a;
                } catch (Exception e) {
                    ofyVar.e(cazVar);
                    throw e;
                }
            case 10:
                uqg uqgVar3 = (uqg) ((pog) this.receiver);
                ps00 ps00Var2 = uqgVar3.r;
                String strE7 = uqgVar3.E6();
                String strF7 = uqgVar3.F6();
                ps00Var2.getClass();
                strE7.getClass();
                ofy ofyVar2 = (ofy) ps00Var2.c;
                caz cazVar2 = (caz) ps00Var2.e;
                ofyVar2.f(cazVar2);
                try {
                    new laz(ofyVar2, cazVar2).a(new tz0(new ih20(strF7, (am0) ps00Var2.k, strE7, qx0.InspirationalListPage)));
                    ofyVar2.c(cazVar2);
                    return Unit.a;
                } catch (Exception e2) {
                    ofyVar2.e(cazVar2);
                    throw e2;
                }
            case 11:
                uqg uqgVar4 = (uqg) ((pog) this.receiver);
                ps00 ps00Var3 = uqgVar4.r;
                String strE8 = uqgVar4.E6();
                String strF8 = uqgVar4.F6();
                ps00Var3.getClass();
                strE8.getClass();
                ofy ofyVar3 = (ofy) ps00Var3.c;
                caz cazVar3 = (caz) ps00Var3.e;
                ofyVar3.f(cazVar3);
                try {
                    new laz(ofyVar3, cazVar3).a(new tz0(new ci20(strF8, (am0) ps00Var3.k, null, strE8, qx0.InspirationalListPage, 4)));
                    ofyVar3.c(cazVar3);
                    return Unit.a;
                } catch (Exception e3) {
                    ofyVar3.e(cazVar3);
                    throw e3;
                }
            case 12:
                uqg uqgVar5 = (uqg) ((pog) this.receiver);
                ps00 ps00Var4 = uqgVar5.r;
                String strE9 = uqgVar5.E6();
                String strF9 = uqgVar5.F6();
                ps00Var4.getClass();
                strE9.getClass();
                ofy ofyVar4 = (ofy) ps00Var4.c;
                caz cazVar4 = (caz) ps00Var4.e;
                ofyVar4.f(cazVar4);
                try {
                    new laz(ofyVar4, cazVar4).a(new tz0(new bi20(strF9, (am0) ps00Var4.k, strE9, qx0.InspirationalListPage)));
                    ofyVar4.c(cazVar4);
                    return Unit.a;
                } catch (Exception e4) {
                    ofyVar4.e(cazVar4);
                    throw e4;
                }
            case 13:
                ((uqg) ((pog) this.receiver)).K6(new cpg(b));
                return Unit.a;
            case 14:
                uqg uqgVar6 = (uqg) ((pog) this.receiver);
                yrg yrgVar = (yrg) uqgVar6.n.b.getValue();
                if ((yrgVar instanceof prg) && (str = (prgVar = (prg) yrgVar).j) != null) {
                    String str2 = prgVar.a;
                    irg irgVar = prgVar.p;
                    if (irgVar instanceof grg) {
                        ln1.f0(a930.G(uqgVar6), null, null, new yz0(str2, uqgVar6, str, (grg) irgVar, null, (byte) 7), 3);
                        ys0Var = ys0.Challenge;
                    } else {
                        uqgVar6.h.a(str);
                        ys0Var = ys0.InspirationalList;
                    }
                    ys0 ys0Var2 = ys0Var;
                    ps00 ps00Var5 = uqgVar6.r;
                    String strE10 = uqgVar6.E6();
                    String strF10 = uqgVar6.F6();
                    ps00Var5.getClass();
                    strE10.getClass();
                    ys0Var2.getClass();
                    ofy ofyVar5 = (ofy) ps00Var5.c;
                    caz cazVar5 = (caz) ps00Var5.e;
                    ofyVar5.f(cazVar5);
                    try {
                        new laz(ofyVar5, cazVar5).a(new tz0(new wyv(null, null, null, null, null, strF10, (am0) ps00Var5.k, null, null, null, strE10, null, null, us0.InspirationalListPage, ys0Var2, 159551)));
                        ofyVar5.c(cazVar5);
                    } catch (Exception e5) {
                        ofyVar5.e(cazVar5);
                        throw e5;
                    }
                    break;
                }
                return Unit.a;
            case 15:
                ((ContentListFragment) this.receiver).c0().H6();
                return Unit.a;
            case 16:
                ((InviteInformationModalDialog) this.receiver).V(false, false);
                return Unit.a;
            case 17:
                Method method = (Method) this.receiver;
                method.getClass();
                if (!Modifier.isStatic(method.getModifiers())) {
                    ckl cklVarE = ckl.e(method.getName());
                    int length = method.getParameterTypes().length;
                    boolean zIsVarArgs = method.isVarArgs();
                    if (cklVarE.equals(uao.i)) {
                        if (length >= 1) {
                            zIsAssignableFrom = true;
                        }
                    } else if (cklVarE.equals(uao.j)) {
                        if (length >= 2 && !zIsVarArgs) {
                            zIsAssignableFrom = true;
                        }
                    } else if (cklVarE.equals(uao.a)) {
                        if (!zIsVarArgs && length == 2) {
                            Class<?> cls = method.getParameterTypes()[1];
                            cls.getClass();
                            if (cls.isAssignableFrom(dgh.class)) {
                                zIsAssignableFrom = true;
                            }
                        }
                    } else if (cklVarE.equals(uao.b)) {
                        if (!zIsVarArgs && length == 3) {
                            Class<?> cls2 = method.getParameterTypes()[1];
                            cls2.getClass();
                            if (cls2.isAssignableFrom(dgh.class)) {
                                zIsAssignableFrom = true;
                            }
                        }
                    } else if (cklVarE.equals(uao.c)) {
                        if (!zIsVarArgs && length == 2) {
                            Class<?> cls3 = method.getParameterTypes()[1];
                            cls3.getClass();
                            if (cls3.isAssignableFrom(dgh.class)) {
                                zIsAssignableFrom = true;
                            }
                        }
                    } else if (cklVarE.equals(uao.g)) {
                        zIsAssignableFrom = true;
                    } else {
                        boolean zEquals = cklVarE.equals(uao.f);
                        Class cls4 = Boolean.TYPE;
                        if (zEquals) {
                            if (length == 1 && !zIsVarArgs && Intrinsics.f(method.getReturnType(), cls4)) {
                                zIsAssignableFrom = true;
                            }
                        } else if (cklVarE.equals(uao.h)) {
                            if (length == 0) {
                                zIsAssignableFrom = true;
                            }
                        } else if (cklVarE.equals(uao.k)) {
                            if (length == 0) {
                                zIsAssignableFrom = true;
                            }
                        } else if (cklVarE.equals(uao.l)) {
                            if (length == 0 && Intrinsics.f(method.getReturnType(), cls4)) {
                                zIsAssignableFrom = true;
                            }
                        } else if (cklVarE.equals(uao.d)) {
                            if (length == 1 && Intrinsics.f(method.getParameterTypes()[0], Object.class)) {
                                zIsAssignableFrom = true;
                            }
                        } else if (cklVarE.equals(uao.e)) {
                            if (Intrinsics.f(method.getReturnType(), Integer.TYPE) && length == 1 && !zIsVarArgs) {
                                zIsAssignableFrom = true;
                            }
                        } else if (uao.z.contains(cklVarE)) {
                            if (length == 1 && !zIsVarArgs) {
                                zIsAssignableFrom = true;
                            }
                        } else if (uao.y.contains(cklVarE)) {
                            if (length == 0) {
                                zIsAssignableFrom = true;
                            }
                        } else if (cklVarE.equals(uao.n) || cklVarE.equals(uao.o)) {
                            zIsAssignableFrom = method.getDeclaringClass().isAssignableFrom(method.getReturnType());
                        } else if (!uao.D.contains(cklVarE)) {
                            String strB = cklVarE.b();
                            if (strB != null) {
                                zIsAssignableFrom = uao.m.f(strB);
                            }
                        } else if (Intrinsics.f(method.getReturnType(), Void.TYPE) && length == 1 && !zIsVarArgs) {
                            zIsAssignableFrom = true;
                        }
                    }
                }
                return Boolean.valueOf(zIsAssignableFrom);
            case 18:
                return Boolean.valueOf(((bp2) this.receiver).c.isJvmCrashCaptureEnabled());
            case 19:
                ((aoh) this.receiver).L1();
                return Unit.a;
            case 20:
                ((aoh) this.receiver).x1();
                return Unit.a;
            case 21:
                yth ythVar = (yth) this.receiver;
                ((nqw) ythVar.d).setValue(Boolean.FALSE);
                ((nqw) ythVar.c).setValue(null);
                return Unit.a;
            case 22:
                ((ListMapViewComposeFragment) this.receiver).requireActivity().getSupportFragmentManager().X();
                return Unit.a;
            case 23:
                e6x e6xVar2 = ((tki) this.receiver).m;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, eli.a((eli) value2, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
                return Unit.a;
            case 24:
                imi imiVar = (imi) this.receiver;
                imiVar.K5();
                SavedActivity savedActivity = ((imu) imiVar.f).a;
                int i2 = CreateListActivity.q;
                ck0 ck0Var = ck0.SavedTab;
                ListLeaveArguments.DeleteList deleteList = ListLeaveArguments.DeleteList.b;
                savedActivity.startActivity(cv5.f(savedActivity, null, rt6.b, fu6.None, ck0Var, ListLeaveArguments.DeleteList.b));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((imi) this.receiver).D6();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((imi) this.receiver).s.g();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((ihn) ((vhn) this.receiver)).a();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                dfj dfjVar = ((pej) this.receiver).a;
                return Integer.valueOf((dfjVar == null || (num = dfjVar.b) == null) ? 100 : num.intValue());
            default:
                dfj dfjVar2 = ((pej) this.receiver).a;
                return Integer.valueOf((dfjVar2 == null || (num2 = dfjVar2.c) == null) ? 200 : num2.intValue());
        }
    }
}
