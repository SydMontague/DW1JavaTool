package de.phoenixstaffel.tmdviewer.scn.instructions;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import de.phoenixstaffel.tmdviewer.scn.SCNFile;

public interface SCNInstruction {

    public static SCNInstruction craft(byte firstByte, SCNFile file, long end) throws IOException {
        Instruction instr = Instruction.get(firstByte);

        try {
            try {
                return instr.getInstruction().getConstructor(SCNFile.class, long.class).newInstance(file, end);
            }
            catch (NoSuchMethodException e) {
                return instr.getInstruction().getConstructor(SCNFile.class).newInstance(file);
            }
        }
        catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
                | NoSuchMethodException | SecurityException e) {
            System.out.println(instr + " has a malformated constructor! " + file.getChannel().position());
            e.printStackTrace();
            return null;
        }

    }

    enum Instruction {

        SET_SELECTION((byte) 0x10, SCNInstructionSetSelection.class),
        UNKNOWN12((byte) 0x12, SCNInstructionUnknown12.class), // Actually part of SET_SELECTION
        JUMP_AND_LINK((byte) 0x13, SCNInstructionJumpAndLink.class),
        JUMP_AND_LINK_TO_FILE((byte) 0x14, SCNInstructionJumpAndLinkToFile.class),
        JUMP_RETURN((byte) 0x15, SCNInstructionJumpReturn.class),
        JUMP((byte) 0x16, SCNInstructionJump.class),
        JUMP_TO_SCRIPT_SECTION((byte) 0x17, SCNInstructionJumpToScriptSection.class),
        SWITCH((byte) 0x18, SCNInstructionSwitch.class),
        IF((byte) 0x19, SCNInstructionIf.class),
        SHOW_TEXTBOX((byte) 0x1A, SCNInstructionShowTextbox.class),
        SET_DIALOG_OWNER((byte) 0x1B, SCNInstructionSetDialogOwner.class),
        SET_TRIGGER((byte) 0x1C, SCNInstructionSetTrigger.class),
        UNSET_TRIGGER((byte) 0x1D, SCNInstructionUnsetTrigger.class),
        SET_PSTAT((byte) 0x1E, SCNInstructionSetPStat.class),
        ADD_PSTAT((byte) 0x1F, SCNInstructionAddPStat.class),
        REDUCE_PSTAT((byte) 0x20, SCNInstructionReducePStat.class),
        STORE_MAPID((byte) 0x21, SCNInstructionStoreMapID.class),
        STORE_DIGIMON_TYPE((byte) 0x22, SCNInstructionStoreDigimonType.class),
        SET_INVENTORY_SIZE((byte) 0x23, SCNInstructionSetInventorySize.class),
        STORE_RANDOM((byte) 0x24, SCNInstructionStoreRandom.class),
        STORE_DATE((byte) 0x25, SCNInstructionStoreDate.class),
        SET_TEXTBOX_SIZE((byte) 0x26, SCNInstructionSetTextboxSize.class),
        FADE_OUT_HUD((byte) 0x27, SCNInstructionFadeOutHUD.class),
        GIVE_ITEM((byte) 0x28, SCNInstructionGiveItem.class),
        TAKE_ITEM((byte) 0x29, SCNInstructionRemoveItem.class),
        ADD_MONEY((byte) 0x2A, SCNInstructionAddMoney.class),
        REDUCE_MONEY((byte) 0x2B, SCNInstructionReduceMoney.class),
        // 2C does not exist at all
        LEARN_MOVE((byte) 0x2D, SCNInstructionLearnMove.class),
        GIVE_CARD((byte) 0x2F, SCNInstructionGiveCard.class),
        TAKE_CARD((byte) 0x30, SCNInstructionTakeCard.class),
        SET_MERIT((byte) 0x31, SCNInstructionSetMerit.class),
        ADD_MERIT((byte) 0x32, SCNInstructionAddMerit.class),
        // 33 sets merit to 0? Not very useful...
        SET_STATS((byte) 0x34, SCNInstructionSetStats.class),
        ADD_STATS((byte) 0x35, SCNInstructionAddStats.class),
        REDUCE_STATS((byte) 0x36, SCNInstructionReduceStats.class),
        ADVANCE_TO_DATE((byte) 0x37, SCNInstructionAdvanceToDate.class),
        ADD_MINUTES_TO_DATE((byte) 0x38, SCNInstructionAddMinutesToDate.class),
        STORE_DIGIMON_TYPUS((byte) 0x3F, SCNInstructionStoreDigimonTypus.class),
        LOAD_DIGIMON((byte) 0x46, SCNInstructionLoadDigimon.class),
        SET_DIGIMON((byte) 0x47, SCNInstructionSetDigimon.class),
        UNLOAD_ENTITY((byte) 0x48, SCNInstructionUnloadEntity.class),
        CALL_DIGIMON_ROUTINE((byte) 0x49, SCNInstructionCallDigimonSubroutine.class), // TODO does weird shit
        WAIT_FOR_ENTITY((byte) 0x4A, SCNInstructionWaitForEntity.class), 
        WARP_TO((byte) 0x4B, SCNInstructionWarpTo.class),
        LOOK_AT((byte) 0x4C, SCNInstructionLookAt.class),
        SET_ROTATION((byte) 0x4D, SCNInstructionSetRotation.class),
        ENTITY_WALK_TO((byte) 0x4E, SCNInstructionEntityWalkTo.class),
        MOVE_CAMERA_TO((byte) 0x4F, SCNInstructionMoveCameraTo.class),
        MOVE_CAMERA_TO_ENTITY((byte) 0x50, SCNInstructionMoveCameraToEntity.class),
        ENTITY_WALK_TO_ENTITY((byte) 0x51, SCNInstructionEntityWalkToEntity.class),
        ENTITY_WALK_TO_WITH_CAMERA((byte) 0x52, SCNInstructionEntityWalkToWithCamera.class),
        ENTITY_WALK_TO_ENTITY_WITH_CAMERA((byte) 0x53, SCNInstructionEntityWalkToEntityWithCamera.class),
        // TODO 0x54, it exists but isn't used
        SET_TEXTBOX_ORIGIN((byte) 0x55, SCNInstructionSetTextboxOrigin.class),
        PLAY_ANIMATION((byte) 0x56, SCNInstructionPlayAnimation.class),
        SET_OBJECT_VISIBILITY((byte) 0x57, SCNInstructionSetObjectVisibility.class),
        TELEPORT((byte) 0x58, SCNInstructionTeleport.class),
        PLAY_SOUND((byte) 0x5A, SCNInstructionPlaySound.class),
        SET_BGM((byte) 0x5D, SCNInstructionSetBGM.class),
        CALL_SUBROUTINE((byte) 0x64, SCNInstructionCallSubroutine.class),
        REMOVE_CONDITION((byte) 0x65, SCNInstructionRemoveCondition.class),
        START_BATTLE((byte) 0x66, SCNInstructionStartBattle.class),
        DELAY((byte) 0x67, SCNInstructionDelay.class),
        SET_TEXTBOX_MODE((byte) 0x68, SCNInstructionSetTexboxMode.class),
        DEAL_MAP_DAMAGE((byte) 0x69, SCNInstructionDealMapDamage.class),
        SET_AUTOTALK((byte) 0x6A, SCNInstructionSetAutotalk.class),
        UNKNOWN6B((byte) 0x6B, SCNInstructionUnknown6B.class), // TODO has something to do with tournaments
        MOVE_ENTITY_TO((byte) 0x6C, SCNInstructionMoveEntityTo.class),
        ROTATE_3DOBJECT((byte) 0x70, SCNInstructionRotate3DObject.class), // TODO figure out how exactly it works
        MOVE_OBJECT_TO((byte) 0x71, SCNInstructionMoveObjectTo.class),
        MOVE_ENTITY_TO_AXIS((byte) 0x72, SCNInstructionMoveEntityToAxis.class),
        MOVE_ENTITY_TO_AXIS_WITH_CAMERA((byte) 0x73, SCNInstructionMoveEntityToAxisWithCamera.class),
        SPAWN_ITEM((byte) 0x74, SCNInstructionSpawnItem.class),
        SPAWN_CHEST((byte) 0x75, SCNInstructionSpawnChest.class),
        SPAWN_BOULDER((byte) 0x76, SCNInstructionSpawnBoulder.class),
        MOVE_BOULDER((byte) 0x77, SCNInstructionMoveBoulder.class),
        DESPAWN_BOULDER((byte) 0x78, SCNInstructionDespawnBoulder.class),
        UNLOAD_MODEL((byte) 0x79, SCNInstructionUnloadModel.class),
        COPY_PSTAT((byte) 0x7A, SCNInstructionCopyPStat.class),
        SECTION_ON_EXIT((byte) 0x7B, SCNInstructionSectionOnExit.class), 
        SET_RECT_IMPASSIBLE((byte) 0x7C, SCNInstructionSetRectImpassible.class),
        SPAWN_SPRITE_AT_LOCATION((byte) 0x7D, SCNInstructionSpawnSpriteAtLocation.class),
        SPAWN_SPRITE_AT_ENTITY((byte) 0x7E, SCNInstructionSpawnSpriteAtEntity.class),
        SET_SCRIPT((byte) 0xFB, SCNInstructionSetScript.class),
        END_SECTION((byte) 0xFE, SCNInstructionEndSection.class),
        GARBAGE((byte) 0xFF, SCNInstructionGarbage.class),
        
        NONE((byte) 0x00, NoneInstruction.class);

        private final byte value;
        private final Class<? extends SCNInstruction> instruction;

        private Instruction(byte value, Class<? extends SCNInstruction> clazz) {
            this.value = value;
            instruction = clazz;
        }

        public byte getValue() {
            return value;
        }

        public static Instruction get(byte value) {
            for (Instruction i : values())
                if (i.getValue() == value)
                    return i;
            
            if(value == (byte) 0x81 || value == (byte) 0x82 || value == 0x0D)
                return NONE;
            
            throw new UnsupportedOperationException(
                    "No instruction for " + Integer.toHexString(Byte.toUnsignedInt(value)) + " found.");
        }

        public Class<? extends SCNInstruction> getInstruction() {
            return instruction;
        }
    }
    
    public String getCode();
    // public default String getCode() {return "";};
    
}

class NoneInstruction implements SCNInstruction {
    private byte instr;
    private byte val;
    
    public NoneInstruction(SCNFile file, long end) throws IOException {
        instr = file.readByte(file.getChannel().position() - 1);
        val = file.readByte();
    }
    
    @Override
    public String getCode() {
        return String.format("NONE 0x%02X 0x%02X", instr, val);
    }
    
}
