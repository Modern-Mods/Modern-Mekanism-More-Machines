package com.jerry.mekmm.common.attachments.component;

import mekanism.common.lib.transmitter.TransmissionType;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;

public record ConnectionConfig(BlockPos pos, Direction direction, TransmissionType type) {

    public static final Codec<ConnectionConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(BlockPos.CODEC.fieldOf("pos").forGetter(ConnectionConfig::pos),
            Direction.CODEC.fieldOf("direction").forGetter(ConnectionConfig::direction),
            TransmissionType.CODEC.fieldOf("type").forGetter(ConnectionConfig::type)).apply(instance, ConnectionConfig::new));
    public static final StreamCodec<ByteBuf, ConnectionConfig> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, ConnectionConfig::pos, Direction.STREAM_CODEC, ConnectionConfig::direction,
            TransmissionType.STREAM_CODEC, ConnectionConfig::type, ConnectionConfig::new);

    /**
     * 保存到NBT
     */
    public void toNBT(ValueOutput tag) {
        tag.putLong("pos", pos.asLong());
        tag.putByte("direction", (byte) direction.ordinal());
        tag.putByte("type", (byte) type.ordinal());
    }

    /**
     * 从NBT加载
     */
    public static ConnectionConfig fromNBT(ValueInput tag) {
        BlockPos pos = BlockPos.of(tag.getLong("pos").orElseThrow());
        Direction dir = Direction.values()[tag.getByteOr("direction", (byte) 0)];
        TransmissionType type = TransmissionType.values()[tag.getByteOr("type", (byte) 0)];
        return new ConnectionConfig(pos, dir, type);
    }
}
