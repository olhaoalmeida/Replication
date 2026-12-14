package com.buuz135.replication.api.matter_fluid;

/** Substitui net.neoforged.neoforge.fluids.capability.IFluidHandler (removido no 26.3); so o enum FluidAction e usado pela API de materia. */
public interface IFluidHandler {

    enum FluidAction {
        EXECUTE,
        SIMULATE;

        public boolean execute() {
            return this == EXECUTE;
        }

        public boolean simulate() {
            return this == SIMULATE;
        }
    }
}
