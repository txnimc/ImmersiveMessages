package toni.immersivemessages;

import net.minecraft.commands.arguments.FloatArgument;
import net.minecraft.commands.arguments.StringArgument;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.arguments.CompoundTagArgument;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import toni.immersivemessages.api.ImmersiveMessage;
import toni.immersivemessages.api.SoundEffect;
import toni.immersivemessages.api.TextAnchor;
import toni.immersivemessages.util.ImmersiveColor;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

public class ImmersiveMessagesCommands {
    
    /** Called when the game builds its command tree (mixin/CommandsMixin), on every loader. */
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(literal("immersivemessages")
            //? if >=26.4 {
            .requires(Commands.hasPermission(net.minecraft.commands.CommandPermissionLevels.LEVEL_GAMEMASTERS))
            //?} else if >=26.1 {
            /*.requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
            *///?} else {
            /*.requires(source -> source.hasPermission(2))
            *///?}
            .then(literal("popup")
                .then(argument("player", EntityArgument.players())
                    .then(argument("duration", FloatArgument.floatArg())
                        .then(argument("title", StringArgument.string())
                            .then(argument("subtitle", StringArgument.greedyString())
                                .executes(context -> {
                                    var players = EntityArgument.getPlayers(context, "player");
                                    var duration = FloatArgument.getFloat(context, "duration");
                                    var title = StringArgument.getString(context, "title");
                                    var subtitle = StringArgument.getString(context, "subtitle");

                                    ImmersiveMessage.popup(duration, title, subtitle)
                                        .sendServer(players);

                                    return 1;
                                })
                            )
                        )
                    )
                )
            )
            .then(literal("toast")
                .then(argument("player", EntityArgument.players())
                    .then(argument("duration", FloatArgument.floatArg())
                        .then(argument("title", StringArgument.string())
                            .then(argument("subtitle", StringArgument.greedyString())
                                .executes(context -> {
                                    var players = EntityArgument.getPlayers(context, "player");
                                    var duration = FloatArgument.getFloat(context, "duration");
                                    var title = StringArgument.getString(context, "title");
                                    var subtitle = StringArgument.getString(context, "subtitle");

                                    ImmersiveMessage.toast(duration, title, subtitle)
                                        .sendServer(players);

                                    return 1;
                                })
                            )
                        )
                    )
                )
            )
            .then(literal("send")
                .then(argument("player", EntityArgument.players())
                    .then(argument("duration", FloatArgument.floatArg())
                        .then(argument("string", StringArgument.greedyString())
                            .executes(context -> {
                                var players = EntityArgument.getPlayers(context, "player");
                                var duration = FloatArgument.getFloat(context, "duration");
                                var string = StringArgument.getString(context, "string");

                                ImmersiveMessage.builder(duration, string)
                                    .slideUp()
                                    .typewriter(1f, false)
                                    .sound(SoundEffect.LOWSHORT)
                                    .fadeIn()
                                    .fadeOut()
                                    .sendServer(players);

                                return 1;
                            })
                        )
                    )
                )
            )
            .then(literal("sendcustom")
                .then(argument("player", EntityArgument.players())
                    .then(argument("data", CompoundTagArgument.compoundTag())
                        .then(argument("duration", FloatArgument.floatArg())
                            .then(argument("string", StringArgument.greedyString())
                                .executes(context -> {
                                    var players = EntityArgument.getPlayers(context, "player");
                                    var duration = FloatArgument.getFloat(context, "duration");
                                    var data = CompoundTagArgument.getCompoundTag(context, "data");
                                    var string = StringArgument.getString(context, "string");

                                    var tooltip = ImmersiveMessage.builder(duration, string);
                                    tooltip.y(0f);
                                    tooltip.animation.withYPosition(0f);

                                    if (data.contains("fadein")) tooltip.fadeIn(number(data, "fadein"));
                                    else if (data.contains("fadeout")) tooltip.fadeOut(number(data, "fadeout"));
                                    else {
                                        tooltip.fadeIn().fadeOut();
                                    }

                                    if (data.contains("typewriter")) tooltip.typewriter(1f, false);
                                    if (data.contains("sound")) tooltip.sound(SoundEffect.LOWSHORT);
                                    if (data.contains("bold")) tooltip.bold();
                                    if (data.contains("italic")) tooltip.italic();
                                    if (data.contains("wrap")) tooltip.wrap(0);

                                    if (data.contains("background")) tooltip.background();
                                    if (data.contains("bgColor")) tooltip.backgroundColor(new ImmersiveColor(color(data, "bgColor").getValue()));
                                    if (data.contains("borderTop")) tooltip.borderTopColor(new ImmersiveColor(color(data, "borderTop").getValue()));
                                    if (data.contains("borderBottom")) tooltip.borderBottomColor(new ImmersiveColor(color(data, "borderBottom").getValue()));
                                    if (data.contains("rainbow")) tooltip.rainbow();

                                    if (data.contains("shake")) tooltip.shake();
                                    if (data.contains("wave")) tooltip.wave();
                                    if (data.contains("obfuscate")) tooltip.obfuscate();
                                    if (data.contains("align")) tooltip.align(TextAnchor.fromInt(integer(data, "align")));
                                    if (data.contains("anchor")) tooltip.anchor(TextAnchor.fromInt(integer(data, "anchor")));
                                    if (data.contains("color")) tooltip.color(color(data, "color"));
                                    if (data.contains("size")) tooltip.size(number(data, "size"));
                                    if (data.contains("y")) tooltip.y(number(data, "y"));
                                    if (data.contains("x")) tooltip.x(number(data, "x"));
                                    if (data.contains("font")) tooltip.font(string(data, "font"));

                                    if (data.contains("slideup")) tooltip.slideUp();
                                    else if (data.contains("slidedown")) tooltip.slideDown();
                                    else if (data.contains("slideleft")) tooltip.slideLeft();
                                    else if (data.contains("slideright")) tooltip.slideRight();
                                    else {
                                        tooltip.slideUp();
                                    }

                                    if (data.contains("slideoutup")) tooltip.slideOutUp();
                                    else if (data.contains("slideoutdown")) tooltip.slideOutDown();
                                    else if (data.contains("slideoutleft")) tooltip.slideOutLeft();
                                    else if (data.contains("slideoutright")) tooltip.slideOutRight();

                                    tooltip.sendServer(players);
                                    return 1;
                                })
                            )
                        )
                    )
                )
            )
        );
    }

    private static float number(CompoundTag data, String key) {
        //? if >=26.1 {
        return data.getFloatOr(key, 0f);
        //?} else {
        /*return data.getFloat(key);
        *///?}
    }

    private static int integer(CompoundTag data, String key) {
        //? if >=26.1 {
        return data.getIntOr(key, 0);
        //?} else {
        /*return data.getInt(key);
        *///?}
    }

    private static String string(CompoundTag data, String key) {
        //? if >=26.1 {
        return data.getStringOr(key, "");
        //?} else {
        /*return data.getString(key);
        *///?}
    }

    private static TextColor color(CompoundTag data, String key) {
        //? if >=1.21 {
        return TextColor.parseColor(string(data, key)).getOrThrow();
        //?} else {
        /*return TextColor.parseColor(string(data, key));
        *///?}
    }
}
