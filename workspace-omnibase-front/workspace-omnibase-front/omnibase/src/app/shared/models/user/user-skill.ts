import { Skill } from "./skill";
import { User } from "./user";

export class UserSkill {
    id!: string;
    rating: number = 0;
    user!: User | null;
    skill!: Skill | null;

    constructor() {
    }
}

