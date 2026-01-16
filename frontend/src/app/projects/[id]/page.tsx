"use client";

import { useEffect, useState, useCallback } from "react";
import api from "@/services/api";
import { useParams, useRouter } from "next/navigation";
import { Button } from "@/components/ui/Button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/Card";
import { Input } from "@/components/ui/Input";
import { Plus, ArrowRight, ArrowLeft } from "lucide-react";

interface Task {
  id: number;
  title: string;
  description: string;
  status: "TODO" | "IN_PROGRESS" | "DONE";
  assignedUserName: string;
}

interface Project {
  id: number;
  name: string;
  description: string;
  ownerName: string;
}

export default function ProjectDetailsPage() {
  const { id } = useParams();
  const [project, setProject] = useState<Project | null>(null);
  const [tasks, setTasks] = useState<Task[]>([]);
  const [loading, setLoading] = useState(true);
  const [newTaskTitle, setNewTaskTitle] = useState("");
  
  const fetchProjectData = useCallback(async () => {
    try {
      const [projRes, tasksRes] = await Promise.all([
        api.get(`/projects/${id}`),
        api.get(`/tasks?projectId=${id}`)
      ]);
      setProject(projRes.data);
      setTasks(tasksRes.data);
    } catch (err) {
      console.error("Failed to load project data", err);
    } finally {
      setLoading(false);
    }
  }, [id]);

  useEffect(() => {
    if (id) fetchProjectData();
  }, [id, fetchProjectData]);

  const handleAddTask = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!newTaskTitle.trim()) return;
    try {
      await api.post("/tasks", {
        title: newTaskTitle,
        projectId: id,
        description: "",
      });
      setNewTaskTitle("");
      fetchProjectData(); // Refresh
    } catch (err) {
      console.error("Failed to add task", err);
    }
  };

  const updateTaskStatus = async (taskId: number, newStatus: string) => {
    try {
      await api.patch(`/tasks/${taskId}/status`, { status: newStatus });
      // Optimistic update or refresh
      setTasks(tasks.map(t => t.id === taskId ? { ...t, status: newStatus as any } : t));
    } catch (err) {
      console.error("Failed to update status", err);
    }
  };

  if (loading) return <div>Loading board...</div>;
  if (!project) return <div>Project not found</div>;

  const columns = [
    { id: "TODO", label: "To Do" },
    { id: "IN_PROGRESS", label: "In Progress" },
    { id: "DONE", label: "Done" },
  ];

  return (
    <div className="flex flex-col h-[calc(100vh-120px)]">
      <div className="mb-6">
        <h1 className="text-2xl font-bold">{project.name}</h1>
        <p className="text-muted-foreground">{project.description}</p>
      </div>

      <div className="flex gap-4 overflow-x-auto pb-4 h-full">
        {columns.map((col) => (
          <div key={col.id} className="flex-1 min-w-[300px] flex flex-col bg-muted/50 rounded-lg p-4 border">
            <h3 className="font-semibold mb-4 text-center">{col.label}</h3>
            
            <div className="flex-1 space-y-3 overflow-y-auto pr-2">
              {tasks.filter(t => t.status === col.id).map(task => (
                <Card key={task.id} className="bg-card cursor-default group relative">
                  <CardContent className="p-4">
                    <h4 className="font-medium text-sm">{task.title}</h4>
                    {task.assignedUserName && (
                      <div className="text-xs text-muted-foreground mt-2">
                        {task.assignedUserName}
                      </div>
                    )}
                    
                    <div className="flex justify-end mt-2 gap-1 opacity-100 transition-opacity">
                      {col.id === "IN_PROGRESS" && (
                         <Button size="icon" variant="ghost" className="h-6 w-6" onClick={() => updateTaskStatus(task.id, "TODO")}>
                            <ArrowLeft className="h-3 w-3" />
                         </Button>
                      )}
                      {col.id === "TODO" && (
                         <Button size="icon" variant="ghost" className="h-6 w-6" onClick={() => updateTaskStatus(task.id, "IN_PROGRESS")}>
                            <ArrowRight className="h-3 w-3" />
                         </Button>
                      )}
                      {col.id === "IN_PROGRESS" && (
                         <Button size="icon" variant="ghost" className="h-6 w-6" onClick={() => updateTaskStatus(task.id, "DONE")}>
                            <ArrowRight className="h-3 w-3" />
                         </Button>
                      )}
                      {col.id === "DONE" && (
                         <Button size="icon" variant="ghost" className="h-6 w-6" onClick={() => updateTaskStatus(task.id, "IN_PROGRESS")}>
                            <ArrowLeft className="h-3 w-3" />
                         </Button>
                      )}
                    </div>
                  </CardContent>
                </Card>
              ))}
            </div>

            {col.id === "TODO" && (
               <form onSubmit={handleAddTask} className="mt-4 pt-4 border-t">
                  <div className="flex gap-2">
                    <Input 
                      placeholder="Add task..." 
                      className="h-8 text-sm"
                      value={newTaskTitle}
                      onChange={(e: React.ChangeEvent<HTMLInputElement>) => setNewTaskTitle(e.target.value)}
                    />
                    <Button type="submit" size="sm" variant="secondary">
                       <Plus className="h-4 w-4" />
                    </Button>
                  </div>
               </form>
            )}
          </div>
        ))}
      </div>
    </div>
  );
}
