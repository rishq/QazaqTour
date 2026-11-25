.class public final Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;
.super Lv23;
.source "r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda"

# interfaces
.implements La23;


# static fields
.field public static final synthetic O:I


# instance fields
.field public I:Lldr;

.field public J:Lel20;

.field public K:Lzup;

.field public L:Lazu;

.field public final M:Lg7;

.field public final N:Lg7;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lhw5;

    .line 2
    .line 3
    invoke-direct {v0}, Lhw5;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lv23;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Licr;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-direct {v0, p0, v1}, Licr;-><init>(Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;B)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lg7;

    .line 11
    .line 12
    sget-object v3, Ltos;->a:Luos;

    .line 13
    .line 14
    const-class v4, Lmcr;

    .line 15
    .line 16
    invoke-virtual {v3, v4}, Luos;->b(Ljava/lang/Class;)Lceh;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    new-instance v5, Lkcr;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    invoke-direct {v5, p0, v6}, Lkcr;-><init>(Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;B)V

    .line 24
    .line 25
    .line 26
    new-instance v6, Lkcr;

    .line 27
    .line 28
    invoke-direct {v6, p0, v1}, Lkcr;-><init>(Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;B)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v2, v4, v5, v0, v6}, Lg7;-><init>(Lceh;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 32
    .line 33
    .line 34
    iput-object v2, p0, Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;->M:Lg7;

    .line 35
    .line 36
    new-instance v0, Licr;

    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    invoke-direct {v0, p0, v1}, Licr;-><init>(Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;B)V

    .line 40
    .line 41
    .line 42
    new-instance v2, Lg7;

    .line 43
    .line 44
    const-class v4, Ldms;

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Luos;->b(Ljava/lang/Class;)Lceh;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v4, Lkcr;

    .line 51
    .line 52
    invoke-direct {v4, p0, v1}, Lkcr;-><init>(Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;B)V

    .line 53
    .line 54
    .line 55
    new-instance v1, Lkcr;

    .line 56
    .line 57
    const/4 v5, 0x3

    .line 58
    invoke-direct {v1, p0, v5}, Lkcr;-><init>(Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;B)V

    .line 59
    .line 60
    .line 61
    invoke-direct {v2, v3, v4, v0, v1}, Lg7;-><init>(Lceh;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 62
    .line 63
    .line 64
    iput-object v2, p0, Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;->N:Lg7;

    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public final I()I
    .locals 0

    .line 1
    const p0, 0x7f0d0031

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final L()I
    .locals 0

    .line 1
    const p0, 0x7f0e0004

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final N()I
    .locals 0

    .line 1
    const p0, 0x7f0a0450

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final P()Lk6o;
    .locals 0

    .line 1
    sget-object p0, Lk6o;->PROFILE:Lk6o;

    .line 2
    .line 3
    return-object p0
.end method

.method public final U(Z)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-super {p0, p1}, Lv23;->U(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final c()Luo1;
    .locals 0

    .line 1
    sget-object p0, Luo1;->PROFILE:Luo1;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 12

    .line 1
    invoke-super/range {p0 .. p1}, Lv23;->onCreate(Landroid/os/Bundle;)V

    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    const-string v1, "Вход или регистрация"

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    new-instance v1, Lcom/qazaqtour/qazaqtour/ui/user/profile/LoginButtonListener;

    invoke-direct {v1, p0}, Lcom/qazaqtour/qazaqtour/ui/user/profile/LoginButtonListener;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/4 v2, -0x2

    const/4 v3, -0x2

    const/16 v4, 0x33

    invoke-direct {v1, v2, v3, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    const/4 v4, 0x0

    .line 5
    const/4 v7, 0x3

    .line 6
    invoke-static {p0, v4, v7}, Ldy9;->b(Landroidx/activity/ComponentActivity;Lf3y;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "ProfileActivity.Key.UserRemoteId"

    .line 14
    .line 15
    const-wide/16 v5, -0x1

    .line 16
    .line 17
    invoke-virtual {v0, v2, v5, v6}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v2

    .line 21
    cmp-long v0, v2, v5

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const-wide/16 v5, 0x0

    .line 26
    .line 27
    cmp-long v0, v2, v5

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v4

    .line 37
    :goto_0
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide v2

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    iget-object v0, p0, Lv23;->s:Ls9;

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    new-instance v2, Lexq;

    .line 49
    .line 50
    const/16 v3, 0x10

    .line 51
    .line 52
    invoke-direct {v2, v3}, Lexq;-><init>(B)V

    .line 53
    .line 54
    .line 55
    iget-object v0, v0, Ls9;->a:Lhm2;

    .line 56
    .line 57
    iget-object v0, v0, Lhm2;->k:Lws10;

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Lexq;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/lang/Number;

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 66
    .line 67
    .line 68
    move-result-wide v2

    .line 69
    :goto_1
    const/4 v8, 0x0

    .line 70
    invoke-super {p0, v8}, Lv23;->U(Z)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/activity/ComponentActivity;->getOnBackPressedDispatcher()Lh4o;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v5, Legn;

    .line 78
    .line 79
    const/16 v6, 0x1c

    .line 80
    .line 81
    invoke-direct {v5, p0, v6}, Legn;-><init>(Ljava/lang/Object;B)V

    .line 82
    .line 83
    .line 84
    const/4 v6, 0x2

    .line 85
    invoke-static {v0, p0, v5, v6}, Lszr;->f(Lh4o;Ll8i;Lkotlin/jvm/functions/Function1;I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {p0}, Ll8i;->getLifecycle()Lm7i;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0}, Lvbh;->B(Lm7i;)Lw7i;

    .line 93
    .line 94
    .line 95
    move-result-object v9

    .line 96
    iget-object v10, p0, Lv23;->t:Lio6;

    .line 97
    .line 98
    if-eqz v10, :cond_2

    .line 99
    .line 100
    new-instance v0, Llv8;

    .line 101
    .line 102
    const/16 v5, 0xa

    .line 103
    .line 104
    move-object v1, p0

    .line 105
    invoke-direct/range {v0 .. v5}, Llv8;-><init>(Ljava/lang/Object;JLkotlin/coroutines/Continuation;B)V

    .line 106
    .line 107
    .line 108
    move-object v11, v4

    .line 109
    invoke-static {v9, v10, v11, v0, v6}, Lln1;->f0(Lto6;Lkotlin/coroutines/CoroutineContext;Lyo6;Lkotlin/jvm/functions/Function2;I)Ly1x;

    .line 110
    .line 111
    .line 112
    new-instance v0, Lun8;

    .line 113
    .line 114
    invoke-direct {v0, p0}, Lun8;-><init>(Ll8i;)V

    .line 115
    .line 116
    .line 117
    iget-object v2, p0, Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;->N:Lg7;

    .line 118
    .line 119
    invoke-virtual {v2}, Lg7;->getValue()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    check-cast v2, Ldms;

    .line 124
    .line 125
    invoke-virtual {v2}, Ldms;->C6()Lycd;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    sget-object v2, Lk7i;->STARTED:Lk7i;

    .line 130
    .line 131
    invoke-interface {p0}, Ll8i;->getLifecycle()Lm7i;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-static {v4}, Lvbh;->B(Lm7i;)Lw7i;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    move-object v1, v0

    .line 140
    new-instance v0, Ldjq;

    .line 141
    .line 142
    const/4 v4, 0x0

    .line 143
    const/4 v6, 0x1

    .line 144
    move-object v5, p0

    .line 145
    invoke-direct/range {v0 .. v6}, Ldjq;-><init>(Lun8;Lk7i;Lycd;Lkotlin/coroutines/Continuation;Ljava/lang/Object;B)V

    .line 146
    .line 147
    .line 148
    move-object v2, v0

    .line 149
    move-object v0, v1

    .line 150
    invoke-static {v9, v11, v11, v2, v7}, Lln1;->f0(Lto6;Lkotlin/coroutines/CoroutineContext;Lyo6;Lkotlin/jvm/functions/Function2;I)Ly1x;

    .line 151
    .line 152
    .line 153
    new-instance v2, Licr;

    .line 154
    .line 155
    invoke-direct {v2, p0, v8}, Licr;-><init>(Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;B)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v0, v2}, Lv23;->S(Lun8;Lkotlin/jvm/functions/Function0;)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :cond_2
    move-object v11, v4

    .line 163
    const-string v0, "mainDispatcher"

    .line 164
    .line 165
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->l(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw v11

    .line 169
    :cond_3
    move-object v11, v4

    .line 170
    const-string v0, "withCurrentUser"

    .line 171
    .line 172
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->l(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw v11
.end method

.method public final onPause()V
    .locals 2

    .line 1
    const-string v0, "ProfileActivity"

    .line 2
    .line 3
    const-string v1, "onPause"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ly;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Lz13;->onPause()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lv23;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;->K:Lzup;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    nop

    .line 9
    .line 10
    .line 11
    const-string v0, "My Profile"

    .line 12
    .line 13
    invoke-static {v0, p0}, Lr01;->e(Ljava/lang/String;Landroidx/fragment/app/q;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/qazaqtour/qazaqtour/ui/user/profile/ProfileActivity;->N:Lg7;

    .line 17
    .line 18
    invoke-virtual {v0}, Lg7;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ldms;

    .line 23
    .line 24
    invoke-virtual {v0}, Ldms;->B6()Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lv23;->K()Lxo1;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    sget-object v0, Luo1;->PROFILE:Luo1;

    .line 32
    .line 33
    invoke-static {p0, v0}, Lxo1;->e(Lxo1;Luo1;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    const-string p0, "performAuthenticationCheck"

    .line 38
    .line 39
    invoke-static {p0}, Lkotlin/jvm/internal/Intrinsics;->l(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    throw p0
.end method

.method public final u()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
