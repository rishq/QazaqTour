package com.qazaqtour.infra.db.database.user;

import com.qazaqtour.infra.db.database.user.UserDatabase_Impl;
import defpackage.ab5;
import defpackage.ae00;
import defpackage.c3v;
import defpackage.ceh;
import defpackage.dht;
import defpackage.ec8;
import defpackage.eot;
import defpackage.g5t;
import defpackage.gqt;
import defpackage.hra;
import defpackage.mkg;
import defpackage.mt10;
import defpackage.myh;
import defpackage.n900;
import defpackage.nht;
import defpackage.pr7;
import defpackage.py10;
import defpackage.qe00;
import defpackage.qri;
import defpackage.r020;
import defpackage.rnt;
import defpackage.tos;
import defpackage.u020;
import defpackage.uos;
import defpackage.v2y;
import defpackage.vnt;
import defpackage.vx10;
import defpackage.w5k;
import defpackage.wou;
import defpackage.x700;
import defpackage.xe3;
import defpackage.xzg;
import defpackage.y9a;
import defpackage.ynt;
import defpackage.zk;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/infra/db/database/user/UserDatabase_Impl;", "Lcom/qazaqtour/infra/db/database/user/UserDatabase;", "<init>", "()V", "infra-db"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UserDatabase_Impl extends UserDatabase {
    public final v2y A;
    public final v2y B;
    public final v2y C;
    public final v2y D;
    public final v2y E;
    public final v2y F;
    public final v2y G;
    public final v2y H;
    public final v2y m;
    public final v2y n;
    public final v2y o;
    public final v2y p;
    public final v2y q;
    public final v2y r;
    public final v2y s;
    public final v2y t;
    public final v2y u;
    public final v2y v;
    public final v2y w;
    public final v2y x;
    public final v2y y;
    public final v2y z;

    public UserDatabase_Impl() {
        final byte b = 0;
        this.m = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b2) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b2 = 2;
        this.n = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b3) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b3 = 5;
        this.o = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b4) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b4 = 6;
        this.p = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b5) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b5 = 7;
        this.q = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b6) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b6 = 8;
        this.r = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b6;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b7) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b7 = 9;
        this.s = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b8 = b7;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b8) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b8 = 10;
        this.t = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b9 = b8;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b9) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b9 = 12;
        this.u = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b10 = b9;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b10) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b10 = HttpConstants.CR;
        this.v = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b11 = b10;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b11) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b11 = 11;
        this.w = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b12 = b11;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b12) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b12 = 14;
        this.x = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b13 = b12;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b13) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b13 = 15;
        this.y = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b14 = b13;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b14) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b14 = 16;
        this.z = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b15 = b14;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b15) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b15 = 17;
        this.A = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b16 = b15;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b16) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b16 = 18;
        this.B = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b17 = b16;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b17) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b17 = 19;
        this.C = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b18 = b17;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b18) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b18 = 20;
        this.D = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b19 = b18;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b19) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b19 = 21;
        this.E = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b110 = b19;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b110) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b20 = 1;
        this.F = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b110 = b20;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b110) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b21 = 3;
        this.G = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b110 = b21;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b110) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
        final byte b22 = 4;
        this.H = myh.b(new Function0(this) { // from class: kt10
            public final /* synthetic */ UserDatabase_Impl c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b110 = b22;
                UserDatabase_Impl userDatabase_Impl = this.c;
                switch (b110) {
                    case 0:
                        return new w5k(userDatabase_Impl);
                    case 1:
                        return new pr7(userDatabase_Impl);
                    case 2:
                        return new a120(userDatabase_Impl);
                    case 3:
                        return new zk(userDatabase_Impl);
                    case 4:
                        return new wou(userDatabase_Impl);
                    case 5:
                        return new e3v(userDatabase_Impl);
                    case 6:
                        return new vx10(userDatabase_Impl);
                    case 7:
                        return new mt10(userDatabase_Impl);
                    case 8:
                        return new ae00(userDatabase_Impl);
                    case 9:
                        return new qe00(userDatabase_Impl);
                    case 10:
                        return new x700(userDatabase_Impl);
                    case 11:
                        return new n900(userDatabase_Impl);
                    case 12:
                        return new xe3(userDatabase_Impl);
                    case 13:
                        return new py10(userDatabase_Impl);
                    case 14:
                        return new ynt(userDatabase_Impl);
                    case 15:
                        return new vnt(userDatabase_Impl);
                    case 16:
                        return new nht(userDatabase_Impl);
                    case 17:
                        return new dht(userDatabase_Impl);
                    case 18:
                        return new rnt(userDatabase_Impl);
                    case 19:
                        return new eot(userDatabase_Impl);
                    case 20:
                        return new gqt(userDatabase_Impl);
                    default:
                        return new ab5(userDatabase_Impl);
                }
            }
        });
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final xe3 A() {
        return (xe3) this.u.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final ab5 B() {
        return (ab5) this.E.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final pr7 C() {
        return (pr7) this.F.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final w5k D() {
        return (w5k) this.m.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final dht E() {
        return (dht) this.A.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final nht F() {
        return (nht) this.z.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final rnt G() {
        return (rnt) this.B.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final vnt H() {
        return (vnt) this.y.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final ynt I() {
        return (ynt) this.x.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final eot J() {
        return (eot) this.C.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final gqt K() {
        return (gqt) this.D.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final wou L() {
        return (wou) this.H.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final c3v M() {
        return (c3v) this.o.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final x700 N() {
        return (x700) this.t.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final n900 O() {
        return (n900) this.w.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final ae00 P() {
        return (ae00) this.r.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final qe00 Q() {
        return (qe00) this.s.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final mt10 R() {
        return (mt10) this.q.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final vx10 S() {
        return (vx10) this.p.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final py10 T() {
        return (py10) this.v.getValue();
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final u020 U() {
        return (u020) this.n.getValue();
    }

    @Override // defpackage.bvt
    public final void d() {
        String[] strArr = {"table_community_ratings", "MapObstacle", r020.TABLE_NAME, "SearchHistoryItem", "UserFavoriteActivity", "UserDefaultPrivacyLevel", "trail_photo_lookup_table", "trail_photos", "blocked_user_table", "userlists", "trail_hero_images", "trail_gallery_sections_available", "ReviewRatingReason", "ReviewParkingCondition", "table_reviews", hra.TableName, "table_review_sync_state", "table_review_obstacles", "table_review_replies"};
        a();
        b();
        qri.U(new g5t((Object) this, (Object) strArr, (Continuation) null, (byte) 12));
    }

    @Override // defpackage.bvt
    public final List e(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // defpackage.bvt
    public final xzg f() {
        return new xzg(this, new LinkedHashMap(), new LinkedHashMap(), "table_community_ratings", "MapObstacle", r020.TABLE_NAME, "SearchHistoryItem", "UserFavoriteActivity", "UserDefaultPrivacyLevel", "trail_photo_lookup_table", "trail_photos", "blocked_user_table", "userlists", "trail_hero_images", "trail_gallery_sections_available", "ReviewRatingReason", "ReviewParkingCondition", "table_reviews", hra.TableName, "table_review_sync_state", "table_review_obstacles", "table_review_replies");
    }

    @Override // defpackage.bvt
    public final mkg g() {
        return new ec8(this);
    }

    @Override // defpackage.bvt
    public final Set n() {
        return new LinkedHashSet();
    }

    @Override // defpackage.bvt
    public final LinkedHashMap p() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        uos uosVar = tos.a;
        ceh cehVarB = uosVar.b(w5k.class);
        y9a y9aVar = y9a.b;
        linkedHashMap.put(cehVarB, y9aVar);
        linkedHashMap.put(uosVar.b(u020.class), y9aVar);
        linkedHashMap.put(uosVar.b(c3v.class), y9aVar);
        linkedHashMap.put(uosVar.b(vx10.class), y9aVar);
        linkedHashMap.put(uosVar.b(mt10.class), y9aVar);
        linkedHashMap.put(uosVar.b(ae00.class), y9aVar);
        linkedHashMap.put(uosVar.b(qe00.class), y9aVar);
        linkedHashMap.put(uosVar.b(x700.class), y9aVar);
        linkedHashMap.put(uosVar.b(xe3.class), y9aVar);
        linkedHashMap.put(uosVar.b(py10.class), y9aVar);
        linkedHashMap.put(uosVar.b(n900.class), y9aVar);
        linkedHashMap.put(uosVar.b(ynt.class), y9aVar);
        linkedHashMap.put(uosVar.b(vnt.class), y9aVar);
        linkedHashMap.put(uosVar.b(nht.class), y9aVar);
        linkedHashMap.put(uosVar.b(dht.class), y9aVar);
        linkedHashMap.put(uosVar.b(rnt.class), y9aVar);
        linkedHashMap.put(uosVar.b(eot.class), y9aVar);
        linkedHashMap.put(uosVar.b(gqt.class), y9aVar);
        linkedHashMap.put(uosVar.b(ab5.class), y9aVar);
        linkedHashMap.put(uosVar.b(pr7.class), y9aVar);
        linkedHashMap.put(uosVar.b(zk.class), y9aVar);
        linkedHashMap.put(uosVar.b(wou.class), y9aVar);
        return linkedHashMap;
    }

    @Override // com.qazaqtour.infra.db.database.user.UserDatabase
    public final zk z() {
        return (zk) this.G.getValue();
    }
}
